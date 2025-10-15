package com.omni.passwordGenerator.PasswordGApplication.model;

import lombok.Data;

@Data
public class PasswordGenerator {
    private String pwd;

    public PasswordGenerator(String pwd){
        this.pwd=pwd;

    }
}
