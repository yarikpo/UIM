package com.uim.user.account.adapter.client.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record CognitoTokenResponseDto(@JsonProperty("id_token") String idToken) {

}
