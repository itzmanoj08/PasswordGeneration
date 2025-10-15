package com.omni.passwordGenerator.PasswordGApplication.jsonUtility;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.omni.passwordGenerator.PasswordGApplication.model.PasswordGenerator;
import org.springframework.core.io.ClassPathResource;

import java.io.File;
import java.io.IOException;

public class JsonWriter {

    private static final String FILE_PATH = "json/password.json";
public static void writePwdToJSON(PasswordGenerator generator){

    ObjectMapper mapper = new ObjectMapper();
    try {
        File file =new ClassPathResource(FILE_PATH).getFile();
        mapper.writerWithDefaultPrettyPrinter().writeValue(file, generator);
        System.out.println("Password saved to JSON file");
    } catch (IOException e) {
        e.printStackTrace();
    }
}
}
