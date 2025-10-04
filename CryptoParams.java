package CrypterCracker.core.models;
// CryptoParams.java
//package cryptocracker.core.models;

public class CryptoParams {
    private String algorithm;
    private String mode;
    private byte[] iv;
    private int keySize;
    
    public CryptoParams(String algorithm, String mode, byte[] iv, int keySize) {
        this.algorithm = algorithm;
        this.mode = mode;
        this.iv = iv;
        this.keySize = keySize;
    }
    
    // Getters and setters
    public String getAlgorithm() { return algorithm; }
    public String getMode() { return mode; }
    public byte[] getIv() { return iv; }
    public int getKeySize() { return keySize; }
}