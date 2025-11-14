package org.atyrpa.cassandrademo.domain;


public class LoginResponseDto {
    private String sessionId;

    public LoginResponseDto(String sessionId) {
        this.sessionId = sessionId;
    }

    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }
}
