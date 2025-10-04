package CrypterCracker.core.crypto;
// AESDecryptor.java
//package cryptocracker.core.crypto;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import javax.crypto.spec.IvParameterSpec;
import java.util.Arrays;

public class AESDecryptor {
    
    public static byte[] decryptAES(byte[] encryptedData, byte[] key, String mode, byte[] iv) 
            throws Exception {
        String transformation = "AES/" + mode + "/PKCS5Padding";
        Cipher cipher = Cipher.getInstance(transformation);
        SecretKeySpec keySpec = new SecretKeySpec(key, "AES");
        
        if (mode.contains("ECB")) {
            cipher.init(Cipher.DECRYPT_MODE, keySpec);
        } else {
            cipher.init(Cipher.DECRYPT_MODE, keySpec, new IvParameterSpec(iv));
        }
        
        return cipher.doFinal(encryptedData);
    }
    
    public static boolean isValidAESKey(byte[] key) {
        int keyLength = key.length;
        return keyLength == 16 || keyLength == 24 || keyLength == 32;
    }
}