package com.nomba.merchantapi.service;

import com.nomba.merchantapi.model.ApiKeyAuthentication;
import com.nomba.merchantapi.model.Merchant;
import com.nomba.merchantapi.repository.MerchantRepo;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.AuthorityUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service
public class AuthenticationService {

    private static final Logger logger = LoggerFactory.getLogger(MerchantService.class);
    private static final String AUTH_TOKEN_HEADER_NAME = "X-API-KEY";
    private static final String AUTH_TOKEN = "Baeldung";

    @Autowired
    MerchantRepo merchantRepo;

    @Autowired
    public AuthenticationService(MerchantRepo merchantRepo) {
        this.merchantRepo = merchantRepo;
    }

    public Authentication getAuthentication(HttpServletRequest request) {
        String apiKey = request.getHeader(AUTH_TOKEN_HEADER_NAME);


        if ("/api/merchant/v1/me".equals(request.getRequestURI()) ){

            return new ApiKeyAuthentication(null,AuthorityUtils.NO_AUTHORITIES);
        }

        if (apiKey == null ) {
            logger.info("You need your Token here.");
            throw new BadCredentialsException("Invalid API Key");
        }

        Merchant merchant = merchantRepo.findByApiKey(apiKey);

        if(merchant != null)return new ApiKeyAuthentication(apiKey, AuthorityUtils.NO_AUTHORITIES);


        logger.info("The Token used here was wrong.");
        throw new BadCredentialsException("Invalid API Key");

    }
}