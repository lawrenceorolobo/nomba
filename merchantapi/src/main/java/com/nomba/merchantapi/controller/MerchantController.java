package com.nomba.merchantapi.controller;

import com.nomba.merchantapi.model.BankDetail;
import com.nomba.merchantapi.model.dto.request.CreateVirtualAccountRequest;
import com.nomba.merchantapi.model.dto.request.MerchantLogInRequest;
import com.nomba.merchantapi.model.dto.response.BankAccountDetailsResponse;
import com.nomba.merchantapi.model.dto.response.TokenDetailsResponse;
import com.nomba.merchantapi.service.MerchantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;

@RestController
@RequestMapping("api/merchant/v1/")
public class MerchantController {

    @Autowired
    MerchantService merchantService;

    @ResponseStatus(HttpStatus.OK)
    @GetMapping("")
    public String getMerchantName() {
        return "Nomba NG LTD";
    }


    @ResponseStatus(HttpStatus.OK)
    @PostMapping("/me")
    public TokenDetailsResponse loginMerchnt(@RequestBody MerchantLogInRequest merchantLogInRequest) {

        if(merchantLogInRequest.password().isEmpty() || merchantLogInRequest.merchantName().isEmpty()) {

             return new TokenDetailsResponse(merchantLogInRequest.merchantName(), "Both Merchant Name and Password input are required");
        }
        String token = merchantService.logMerchantIn(merchantLogInRequest.merchantName(), merchantLogInRequest.password());

        if (token == null) return new TokenDetailsResponse(merchantLogInRequest.merchantName(), "One or Both Parameter passed are wrong.");

        return new TokenDetailsResponse(merchantLogInRequest.merchantName(), token);

    }

    @ResponseStatus(HttpStatus.OK)
    @GetMapping("accountDetails/{nuban}")
    public BankAccountDetailsResponse getBankDetails(@PathVariable String nuban) {

        Optional<BankDetail> bankDetails = merchantService.getBankDetailsByNuban(nuban);


        return bankDetails
                .map(details ->  new BankAccountDetailsResponse(bankDetails.get().getAccountName(), bankDetails.get().getBank(), bankDetails.get().getAccountNumber()))
                .orElseGet(() -> {
                    return new BankAccountDetailsResponse("Not Found", "N/A", nuban);
                });

    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("accountDetails")
    public BankAccountDetailsResponse createBankDetails(@RequestBody CreateVirtualAccountRequest createVirtualAccountRequest) {

           BankDetail bankDetail = merchantService.createBankDetailsByBvn(createVirtualAccountRequest.accountName(), createVirtualAccountRequest.bvn());
        return new BankAccountDetailsResponse(bankDetail.getAccountName(), bankDetail.getBank(), bankDetail.getAccountNumber());
    }

//    Optional<BankDetails> maybeDetails = service.getBankDetailsByNuban("12345678901");
//
//maybeDetails.ifPresentOrElse(
//    details -> System.out.println("Found: " + details.getBankName()),
//            () -> System.out.println("No account found.")
//            );

}
