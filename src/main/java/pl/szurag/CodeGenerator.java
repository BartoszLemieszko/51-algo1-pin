package pl.szurag;

import java.security.SecureRandom;

public class CodeGenerator {
    private static CodeGenerator instance;
    private static final String SEED = "SEED";
    private SecureRandom secureRandom;

    private CodeGenerator() {}

    public static CodeGenerator getInstance() {
        if (instance == null) {
            instance = new CodeGenerator();
        }
        return instance;
    }

    public static String getCode(Type type) {
        int length;
        String chars;

        switch (type) {
            case FOUR_DIGITS -> {
                length = 4;
                chars = "0123456789";
            }
            case SIX_DIGITS -> {
                length = 6;
                chars = "0123456789";
            }
            case TWELVE_LETTERS -> {
                length = 12;
                chars = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
            }
            case SIXTEEN_LETTERS -> {
                length = 16;
                chars = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
            }
            default -> throw new IllegalArgumentException("Invalid type for code generation");
        }

        StringBuilder code = new StringBuilder();
        SecureRandom random = getInstance().getSecureRandom();
        for (int i = 0; i < length; i++) {
            int idx = random.nextInt(chars.length());
            code.append(chars.charAt(idx));
        }
        return code.toString();
    }

    private SecureRandom getSecureRandom() {
        if (secureRandom == null) {
            secureRandom = new SecureRandom();
            secureRandom.setSeed(SEED.getBytes());
        }
        return secureRandom;
    }
}