package com.uim.user.account.adapter.client;

import com.uim.user.account.adapter.client.model.CognitoTokenResponseDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(name = "cognitoClient", url = "${auth.cognitoUri}")
public interface CognitoClient {

    @PostMapping(value = "/oauth2/token", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    CognitoTokenResponseDto getToken(
            @RequestHeader(HttpHeaders.AUTHORIZATION) String basicAuth,
            @RequestHeader(HttpHeaders.CONTENT_TYPE) String contentType,
            @RequestBody MultiValueMap<String, String> formParams
    );
}
