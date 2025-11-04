package com.nomba.merchantapi.repository;

import com.nomba.merchantapi.model.Merchant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MerchantRepo extends JpaRepository<Merchant,String> {

    Merchant findByName(String merchantName);
}
