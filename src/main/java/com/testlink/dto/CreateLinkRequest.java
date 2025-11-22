package com.testlink.dto;


import jakarta.validation.constraints.NotBlank;

public class CreateLinkRequest {
   @NotBlank
    private String targetUrl;
    private String code;
    public String getTargetUrl() {
        return targetUrl;
    }
    public void setTargetUrl(String targetUrl) {
        this.targetUrl = targetUrl;
    }
    public String getCode() {
        return code;
    }
    public void setCode(String code) {
        this.code = code;
    }

}
