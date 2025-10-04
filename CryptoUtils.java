package CrypterCracker.core.crypto;
// CryptoUtils.java
//package cryptocracker.core.crypto;

import javax.crypto.*;
import javax.crypto.spec.*;
import java.security.*;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;
import java.util.HexFormat;

public class CryptoUtils {
    
    public static String bytesToHex(byte[] bytes) {
        return HexFormat.of().formatHex(bytes);
    }
    
    public static byte[] hexToBytes(String hex) {
        return HexFormat.of().parseHex(hex);
    }
    
    public static boolean isPrintableText(byte[] data) {
        int printableCount = 0;
        for (byte b : data) {
            if (b >= 32 && b <= 126) { // ASCII printable characters
                printableCount++;
            }
        }
        return (printableCount * 100.0 / data.length) > 80; // 80% printable
    }
}