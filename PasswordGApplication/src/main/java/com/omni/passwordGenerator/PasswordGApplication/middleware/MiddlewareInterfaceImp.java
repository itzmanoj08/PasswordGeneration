package com.omni.passwordGenerator.PasswordGApplication.middleware;

import org.springframework.stereotype.Component;

@Component
public class MiddlewareInterfaceImp implements MiddlewareInterface{

    @Override
    public boolean check(String password) {
        if(password==null || password.length() !=9){
            return false;
        }
        if (!Character.isUpperCase(password.charAt(0))){
            return false;
        }

        boolean isDigit=password.chars().anyMatch(Character::isDigit);
        boolean isSpecial=password.chars().anyMatch(c->"!@#$%^&*()_+><:{}|?".indexOf(c)>=0);

        return isDigit && isSpecial;
    }
}
