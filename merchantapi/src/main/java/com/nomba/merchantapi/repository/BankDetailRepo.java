package com.nomba.merchantapi.repository;

import com.nomba.merchantapi.model.BankDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BankDetailRepo extends JpaRepository<BankDetail,String> {

    public Optional<BankDetail> findByAccountNumber(String accountNumber);
}
