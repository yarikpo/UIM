package com.uim.user.account.adapter.web;

import com.uim.user.account.adapter.client.AccountClientAdapter;
import com.uim.user.account.adapter.client.model.CognitoTokenResponseDto;
import com.uim.user.account.adapter.client.model.TokenDto;
import com.uim.user.account.adapter.client.model.UrlDto;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class AuthenticationController {

    @Value("${auth.cognitoUri}")
    private String cognitoUri;

    @Value("${spring.security.oauth2.resourceserver.jwt.clientId}")
    private String clientId;

    private String redirectUri = "http://localhost:5173/oauth2/idpresponse";

    private final AccountClientAdapter accountClientAdapter;

    @GetMapping("/auth/url")
    public UrlDto url() {
        String url = cognitoUri +
                "/oauth2/authorize?" +
                "client_id=" + clientId +
                "&redirect_uri=" + redirectUri +
                "&response_type=code" +
                "&scope=email+openid+profile";

        return new UrlDto(url);
    }

    @GetMapping("/auth/callback")
    public ResponseEntity<TokenDto> callback(@RequestParam String code) {
        CognitoTokenResponseDto cognitoToken = accountClientAdapter.getTokenByCode(code);
        return ResponseEntity.ok(new TokenDto(cognitoToken.idToken()));
    }
}
