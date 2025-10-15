package com.omni.passwordGenerator.PasswordGApplication;

import com.omni.passwordGenerator.PasswordGApplication.jsonUtility.JsonWriter;
import com.omni.passwordGenerator.PasswordGApplication.middleware.MiddlewareInterface;
import com.omni.passwordGenerator.PasswordGApplication.middleware.MiddlewareInterfaceImp;
import com.omni.passwordGenerator.PasswordGApplication.model.PasswordGenerator;
import com.omni.passwordGenerator.PasswordGApplication.service.PasswordService;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.ResponseEntity;

import java.io.File;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class PasswordGApplicationTests {

    private static  MiddlewareInterface middleware;
    private static PasswordService service;
    @Autowired
    private TestRestTemplate templete;

    @BeforeAll
    public static void beforeAll(){
        middleware=new MiddlewareInterfaceImp();
        service=new PasswordService(middleware);
    }

    @Test
    public void testWithMain(){
        PasswordGApplication.main(new String[]{});
    }

	@Test
	void testWithWrongPwd() {
      assertFalse(middleware.check("Qurmd#"));
	}

    @Test
    public void testWithValidPwd(){
        assertTrue(middleware.check("Qiwj&kd2y"));
    }

    @Test
    public void testWithNull(){
        assertFalse(middleware.check("null"));
    }

    @Test
    public void testWithNull2(){
        assertFalse(middleware.check(null));
    }
    @Test
    public void testWithoutDigitAndSpecialChar(){
        assertFalse(middleware.check("Qiwjdkdy"));
    }
    @Test
    public void testWithOutDigit(){
        assertFalse(middleware.check("Qiwj&kdy"));
    }

    @Test
    public void testWithFirstChar(){
        assertFalse(middleware.check("siwj&kd2y"));
    }

    //======== test cases for service class============
    @Test
    public void generatedPwdNotNull(){
        assertNotNull(service.generatePassword().getPwd());
    }

    // =========test cases for controller================

    @Test
    public void testController(){
        ResponseEntity<PasswordGenerator> response=templete.getForEntity("/global/get",PasswordGenerator.class);
        assertNotNull(response.getBody());

    }

    @Test
    public void testJsonWriterClass(){
        new JsonWriter();
    }
    //test cases for JsonWriter class
    @Test
    public void testJsonWriter(){
        PasswordGenerator app=new PasswordGenerator("W#1jdimd");
        JsonWriter.writePwdToJSON(app);
    }
    @Test
    public void testJsonWriter2(){
        File file = new File("target/classes/json/password.json");
        File backup = new File("target/classes/json/time_backup.json");
        if (file.exists())
            file.renameTo(backup);
        try{
            PasswordGenerator app=new PasswordGenerator("W#1jdimd");
            JsonWriter.writePwdToJSON(app);
        }finally {
            if (backup.exists())
                backup.renameTo(file);
        }

    }



}
