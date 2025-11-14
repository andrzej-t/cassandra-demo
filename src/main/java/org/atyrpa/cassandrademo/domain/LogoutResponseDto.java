package org.atyrpa.cassandrademo.domain;


public class LogoutResponseDto {

    private String message;

    public LogoutResponseDto(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
