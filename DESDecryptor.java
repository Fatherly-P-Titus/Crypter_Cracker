package CrypterCracker.core.crypto;
// DESDecryptor.java
//package cryptocracker.core.crypto;

import javax.crypto.Cipher;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESedeKeySpec;
import javax.crypto.spec.IvParameterSpec;
import java.security.spec.KeySpec;

public class DESDecryptor {
    
    public static byte[] decryptDES(byte[] encryptedData, byte[] key, String mode, byte[] iv) 
            throws Exception {
        Cipher cipher = Cipher.getInstance("DES/" + mode + "/PKCS5Padding");
        DESKeySpec desKeySpec = new DESKeySpec(key);
        SecretKeyFactory keyFactory = SecretKeyFactory.getInstance("DES");
        
        if (mode.contains("ECB")) {
            cipher.init(Cipher.DECRYPT_MODE, keyFactory.generateSecret(desKeySpec));
        } else {
            cipher.init(Cipher.DECRYPT_MODE, keyFactory.generateSecret(desKeySpec), 
                       new IvParameterSpec(iv));
        }
        
        return cipher.doFinal(encryptedData);
    }
    
    public static byte[] decrypt3DES(byte[] encryptedData, byte[] key, String mode, byte[] iv) 
            throws Exception {
        Cipher cipher = Cipher.getInstance("DESede/" + mode + "/PKCS5Padding");
        DESedeKeySpec desKeySpec = new DESedeKeySpec(key);
        SecretKeyFactory keyFactory = SecretKeyFactory.getInstance("DESede");
        
        if (mode.contains("ECB")) {
            cipher.init(Cipher.DECRYPT_MODE, keyFactory.generateSecret(desKeySpec));
        } else {
            cipher.init(Cipher.DECRYPT_MODE, keyFactory.generateSecret(desKeySpec), 
                       new IvParameterSpec(iv));
        }
        
        return cipher.doFinal(encryptedData);
    }
}