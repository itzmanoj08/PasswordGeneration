package com.omni.passwordGenerator.PasswordGApplication.service;

import com.omni.passwordGenerator.PasswordGApplication.jsonUtility.JsonWriter;
import com.omni.passwordGenerator.PasswordGApplication.middleware.MiddlewareInterface;
import com.omni.passwordGenerator.PasswordGApplication.model.PasswordGenerator;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class PasswordService {

    private final MiddlewareInterface middleware;
    private final Random random=new Random();
    private static final String upperCase="ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String lowerCase="abcdefghijklmnopqrstuvwxyz";
    private static final String digit="0123456789";
    private static final String specialChar="!@#$%^&*()_+><:{}|?";
    private static final String merge=upperCase+lowerCase+digit+specialChar;

    public PasswordService(MiddlewareInterface middleware){
        this.middleware = middleware;
    }

    public PasswordGenerator generatePassword() {
        String password;

        do {
            StringBuilder builder = new StringBuilder();

            builder.append(upperCase.charAt(random.nextInt(upperCase.length())));

            for (int i = 0; i < 8; i++) {
                builder.append(merge.charAt(random.nextInt(merge.length())));
            }

            password = builder.toString();
        } while (!middleware.check(password));
            PasswordGenerator gen = new PasswordGenerator("");
            gen.setPwd(password);
            JsonWriter.writePwdToJSON(gen);
            return gen;

    }
}
