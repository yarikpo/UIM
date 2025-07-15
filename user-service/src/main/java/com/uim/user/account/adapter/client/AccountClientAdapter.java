package com.uim.user.account.adapter.client;

import com.uim.user.account.adapter.client.model.CognitoTokenResponseDto;

public interface AccountClientAdapter {

    CognitoTokenResponseDto getTokenByCode(String code);
}
