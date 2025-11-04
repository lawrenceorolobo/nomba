package com.nomba.merchantapi.service;

import com.nomba.merchantapi.model.ApiKeyAuthentication;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.AuthorityUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.context.SecurityContextHolder;


public class AuthenticationService {

    private static final Logger logger = LoggerFactory.getLogger(MerchantService.class);
    private static final String AUTH_TOKEN_HEADER_NAME = "X-API-KEY";
    private static final String AUTH_TOKEN = "Baeldung";

    public static Authentication getAuthentication(HttpServletRequest request) {
        String apiKey = request.getHeader(AUTH_TOKEN_HEADER_NAME);


        if ("/api/merchant/v1/me".equals(request.getRequestURI()) ){

            return new ApiKeyAuthentication(null,AuthorityUtils.NO_AUTHORITIES);
        }

        if (apiKey == null || !apiKey.equals(AUTH_TOKEN)) {
            logger.info("The Token used here was wrong.");
            throw new BadCredentialsException("Invalid API Key");
        }

        return new ApiKeyAuthentication(apiKey, AuthorityUtils.NO_AUTHORITIES);
    }
}