package org.atyrpa.cassandrademo.domain;


public class RegistrationResponseDto {

    private String response;

    public RegistrationResponseDto(String response) {
        this.response = response;
    }

    public String getResponse() {
        return response;
    }

    public void setResponse(String response) {
        this.response = response;
    }
}
