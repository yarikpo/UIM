package com.uim.user.account.adapter.client.exception;

public class CognitoClientUnavailable extends RuntimeException {

    public static final String COGNITO_UNAVAILABLE_MESSAGE = "Unexpected Cognito exception";

    public CognitoClientUnavailable() {
        super(COGNITO_UNAVAILABLE_MESSAGE);
    }

    public CognitoClientUnavailable(Throwable cause) {
        super(COGNITO_UNAVAILABLE_MESSAGE, cause);
    }
}
