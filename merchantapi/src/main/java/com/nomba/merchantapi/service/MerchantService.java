package com.nomba.merchantapi.service;

import com.nomba.merchantapi.model.BankDetail;
import com.nomba.merchantapi.model.Merchant;
import com.nomba.merchantapi.repository.BankDetailRepo;
import com.nomba.merchantapi.repository.MerchantRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

@Service
public class MerchantService {

    private static final Logger logger = LoggerFactory.getLogger(MerchantService.class);

    private final String BANK_NAME = "nomba";

    @Autowired
    MerchantRepo merchantRepo;

    private static final Random random = new Random();

    private static final AtomicLong COUNTER = new AtomicLong(1);

    private static final Set<String> generatedNumbers = new HashSet<>();

    private static final String encryptString = "2345";

    @Autowired
    private BankDetailRepo bankDetailRepo;

    private final List<BankDetail> database = new ArrayList<>();

    public Optional<BankDetail> getBankDetailsByNuban(String nuban) {

        Optional<BankDetail> bankDetail = bankDetailRepo.findByAccountNumber(nuban);

        if (bankDetail.isEmpty()) {
            logger.info("There is no account with the nuban {}",nuban);
            return Optional.empty();
        }
        else {
            return bankDetail;

        }

    }

    public String logMerchantIn(String merchantName, String merchantPassword) {

        try{

            // Convert key to 16 bytes (pad with zeros)
            byte[] keyBytes = new byte[16];
            MessageDigest sha = MessageDigest.getInstance("SHA-1");
            byte[] keyInput = sha.digest(encryptString.getBytes(StandardCharsets.UTF_8));

            System.arraycopy(keyInput, 0, keyBytes, 0, 16);

            SecretKeySpec key = new SecretKeySpec(keyBytes, "AES");

            // AES/ECB/PKCS5Padding
            Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");


            cipher.init(Cipher.ENCRYPT_MODE, key);
            byte[] encrypted = cipher.doFinal(merchantPassword.getBytes(StandardCharsets.UTF_8));
            String encryptedBase64 = Base64.getEncoder().encodeToString(encrypted);
            logger.info("Encrypted (Base64) = " + encryptedBase64);

            Merchant targetMerchant = merchantRepo.findByName(merchantName);

            if (targetMerchant == null) {

                logger.info("There is no merchant with the name {}",merchantName);
                return null;
            }

            // Encrypt
            if (encryptedBase64.equals(targetMerchant.getApiSecret())) {

                return targetMerchant.getApiKey();

            }else{

                logger.info("The merchant api secret is incorrect");
                return null;
            }
        }catch (Exception e){

            logger.error("There was an Exception encountered {}",e.getMessage());
            return null;

        }


    }

    private void updateCodeBankDetailsCache(List<BankDetail> bankDetails){

        if(!database.isEmpty()){
            database.clear();
        }

        database.addAll(bankDetails);

    }

    public BankDetail createBankDetailsByBvn(String accountName, String bvn) {

         List<String> genNuban = new ArrayList<>();

         if(!database.isEmpty()){

             updateCodeBankDetailsCache(bankDetailRepo.findAll());
         }

        for(BankDetail accountdetail: database){
            genNuban.add(accountdetail.getAccountNumber());

        }

        generatedNumbers.addAll(genNuban);
        LocalDateTime now = LocalDateTime.now();
        String newNuban = generateUniqueAccountNumber();

        BankDetail newBankDetail = new BankDetail();
        newBankDetail.setAccountNumber(newNuban);
        newBankDetail.setAccountName(accountName);
        newBankDetail.setBvn(bvn);
        newBankDetail.setBank(BANK_NAME);
        newBankDetail.setInitiatedTime(now);


        database.add(newBankDetail);
        bankDetailRepo.save(newBankDetail);

        return newBankDetail;

    }


    public static synchronized String generateUniqueAccountNumber() {
        String accountNumber;

        do {
            // Generate a random 11-digit number (no leading zeros)
            long randomNumber = 10000000000L + (long)(random.nextDouble() * 90000000000L);
            accountNumber = String.valueOf(randomNumber);
        } while (generatedNumbers.contains(accountNumber));

        generatedNumbers.add(accountNumber);
        return accountNumber;
    }

}
