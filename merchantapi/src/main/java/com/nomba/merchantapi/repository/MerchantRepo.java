package com.nomba.merchantapi.repository;

import com.nomba.merchantapi.model.Merchant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

@Repository
public interface MerchantRepo extends JpaRepository<Merchant,Long> {

    Merchant findByName(String name);

    Merchant findByApiKey(String apiKey);
}



