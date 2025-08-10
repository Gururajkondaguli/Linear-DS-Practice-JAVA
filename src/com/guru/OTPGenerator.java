package com.guru;
import java.security.SecureRandom;

public class OTPGenerator {
    private static final String DIGITS = "0123456789";
    private static final SecureRandom random = new SecureRandom();

    public static String generateOTP(int length) {
        StringBuilder otp = new StringBuilder();

        for (int i = 0; i < length; i++) {
            int index = random.nextInt(DIGITS.length());
            otp.append(DIGITS.charAt(index));
        }

        return otp.toString();
    }

    public static void main(String[] args) {
        int otpLength = 6; // you can change length here
        String otp = generateOTP(otpLength);
        System.out.println("Generated OTP: " + otp);
    }
}

