package com.uim.user.account.adapter.client;

import com.uim.user.account.adapter.client.exception.CognitoClientUnavailable;
import com.uim.user.account.adapter.client.model.CognitoTokenResponseDto;
import feign.FeignException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;

import java.util.Base64;

@RequiredArgsConstructor
@Component
public class AccountClientAdapterImpl implements AccountClientAdapter {

    private final CognitoClient cognitoClient;

    @Value("${spring.security.oauth2.resourceserver.jwt.clientId}")
    private String clientId;
    @Value("${spring.security.oauth2.resourceserver.jwt.clientSecret}")
    private String clientSecret;

    private String redirectUri = "http://localhost:5173/oauth2/idpresponse";


    @Override
    public CognitoTokenResponseDto getTokenByCode(String code) {
        String auth = clientId + ":" + clientSecret;
        String encodedAuth = Base64.getEncoder().encodeToString(auth.getBytes());

        MultiValueMap<String, String> form = new LinkedMultiValueMap<>();
        form.add("grant_type", "authorization_code");
        form.add("client_id", clientId);
        form.add("code", code);
        form.add("redirect_uri", redirectUri);

        try {
            return cognitoClient.getToken(
                    "Basic " + encodedAuth,
                    MediaType.APPLICATION_FORM_URLENCODED_VALUE,
                    form
            );
        } catch (FeignException.FeignClientException e) {
            throw new CognitoClientUnavailable(e);
        }
    }
}
