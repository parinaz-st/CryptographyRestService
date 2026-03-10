package com.cryptography.dto.Request;

import java.util.Base64;

public class DecryptReqDto {

    private String cipherText;

    public String getCipherText() {
        return cipherText;
    }

    public void setCipherText(String cipherText) {
        this.cipherText = cipherText;
    }

    private String getBase64OfCipherTest(){
        return Base64.getEncoder().encodeToString(cipherText.getBytes());
    }
}
