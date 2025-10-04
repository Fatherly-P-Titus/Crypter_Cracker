package CrypterCracker.core.models;
// AttackResult.java
//package cryptocracker.core.models;

public class AttackResult {
    private boolean success;
    private String decryptedText;
    private String keyOrPassword;
    private long attempts;
    private long duration;
    
    public AttackResult(boolean success, String decryptedText, String keyOrPassword, long attempts) {
        this.success = success;
        this.decryptedText = decryptedText;
        this.keyOrPassword = keyOrPassword;
        this.attempts = attempts;
    }
    
    // Getters and setters
    public boolean isSuccess() { return success; }
    public String getDecryptedText() { return decryptedText; }
    public String getKeyOrPassword() { return keyOrPassword; }
    public long getAttempts() { return attempts; }
    public long getDuration() { return duration; }
    public void setDuration(long duration) { this.duration = duration; }
}