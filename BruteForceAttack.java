package CrypterCracker.core.attacks;
// BruteForceAttack.java
//package cryptocracker.core.attacks;

import CrypterCracker.core.crypto.DESDecryptor;
import CrypterCracker.core.crypto.AESDecryptor;
import CrypterCracker.core.crypto.CryptoUtils;
import CrypterCracker.core.models.AttackResult;
import javafx.concurrent.Task;

import java.util.concurrent.atomic.AtomicBoolean;

public class BruteForceAttack {
    
    private AtomicBoolean stopFlag = new AtomicBoolean(false);
    
    public Task<AttackResult> bruteForceDES(byte[] encryptedData, String mode, byte[] iv, 
                                           int maxKeyLength, String charset, 
                                           long maxAttempts) {
        return new Task<>() {
            @Override
            protected AttackResult call() throws Exception {
                long attempts = 0;
                byte[] testKey = new byte[maxKeyLength];
                
                // Simple demonstration - in real implementation, you'd use proper brute force
                for (int i = 0; i < 256 && !stopFlag.get() && attempts < maxAttempts; i++) {
                    for (int j = 0; j < maxKeyLength; j++) {
                        testKey[j] = (byte) ((i + j) % 256);
                    }
                    
                    try {
                        byte[] decrypted = DESDecryptor.decryptDES(encryptedData, testKey, mode, iv);
                        if (CryptoUtils.isPrintableText(decrypted)) {
                            String decryptedText = new String(decrypted);
                            if (isLikelyText(decryptedText)) {
                                return new AttackResult(true, decryptedText, 
                                    CryptoUtils.bytesToHex(testKey), attempts);
                            }
                        }
                    } catch (Exception e) {
                        // Wrong key, continue
                    }
                    
                    attempts++;
                    updateProgress(attempts, maxAttempts);
                    
                    if (attempts % 1000 == 0) {
                        updateMessage("Attempts: " + attempts + ", Current key: " + 
                                    CryptoUtils.bytesToHex(testKey));
                    }
                }
                
                return new AttackResult(false, null, null, attempts);
            }
        };
    }
    
    public Task<AttackResult> bruteForceAES(byte[] encryptedData, String mode, byte[] iv, 
                                           int keySize, long maxAttempts) {
        return new Task<>() {
            @Override
            protected AttackResult call() throws Exception {
                long attempts = 0;
                byte[] testKey = new byte[keySize / 8];
                
                // Simplified demonstration
                for (int i = 0; i < 10000 && !stopFlag.get() && attempts < maxAttempts; i++) {
                    // Generate test key (in real implementation, use proper key generation)
                    for (int j = 0; j < testKey.length; j++) {
                        testKey[j] = (byte) ((i * 31 + j * 7) % 256);
                    }
                    
                    try {
                        byte[] decrypted = AESDecryptor.decryptAES(encryptedData, testKey, mode, iv);
                        if (CryptoUtils.isPrintableText(decrypted)) {
                            String decryptedText = new String(decrypted);
                            if (isLikelyText(decryptedText)) {
                                return new AttackResult(true, decryptedText, 
                                    CryptoUtils.bytesToHex(testKey), attempts);
                            }
                        }
                    } catch (Exception e) {
                        // Wrong key, continue
                    }
                    
                    attempts++;
                    updateProgress(attempts, maxAttempts);
                    
                    if (attempts % 1000 == 0) {
                        updateMessage("Attempts: " + attempts);
                    }
                }
                
                return new AttackResult(false, null, null, attempts);
            }
        };
    }
    
    private boolean isLikelyText(String text) {
        if (text == null || text.length() < 10) return false;
        
        int letterCount = 0;
        int spaceCount = 0;
        
        for (char c : text.toCharArray()) {
            if (Character.isLetter(c)) letterCount++;
            if (Character.isWhitespace(c)) spaceCount++;
        }
        
        return (letterCount * 100.0 / text.length()) > 60 && 
               (spaceCount * 100.0 / text.length()) > 5;
    }
    
    public void stop() {
        stopFlag.set(true);
    }
}