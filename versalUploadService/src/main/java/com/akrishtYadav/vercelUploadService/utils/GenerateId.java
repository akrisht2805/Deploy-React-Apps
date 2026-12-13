package com.akrishtYadav.vercelUploadService.utils;
import org.springframework.stereotype.Component;

import java.util.concurrent.ThreadLocalRandom;

@Component
public class GenerateId {

    //a function to generate 7 character id;
    public String generateId(){
        String characters = "1234567890qwertyuiopasdfghjklzxcvbnm";
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < 7; i++) {
            int index = ThreadLocalRandom.current().nextInt(0, characters.length());
            sb.append(characters.charAt(index));
        }

        return sb.toString();
    }
}
