package com.cryptography.dto.Response;

public class EncryptResDto {
    private String cipherText;

    public String getCipherText() {
        return cipherText.toLowerCase();
    }

    public void setCipherText(String cipherText) {
        this.cipherText = cipherText;
    }
}
