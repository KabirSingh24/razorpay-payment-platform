package com.prod_backend.razorpay.common.util;

import java.security.SecureRandom;
import java.util.Base64;

public class RandomizerUtil {

    // So our application spring boot can call too
    // many people so what to do in that we use SECURE_RANDOM class in java its use to,
    // took a byte[] array and generate the value in it based on the size of the byte of and its thread
    // safe so that's why we use this so if in future many people call the spring boot application but its thread safe so no waiting is required


    //SecureRandom is thread-safe, so one shared instance is fine, and it is cryptographically secure, unlike Random.

    private static final SecureRandom SECURE_RANDOM = new SecureRandom();

    public static String randomBase64(int length){

        byte[] buf=new byte[length];
        SECURE_RANDOM.nextBytes(buf);
        return Base64.getUrlEncoder().withoutPadding().encodeToString(buf);
    }


}
