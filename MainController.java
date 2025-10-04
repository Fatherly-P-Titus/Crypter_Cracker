package CrypterCracker.controller;
// MainController.java
//package cryptocracker.controller;

import CryptoCracker.core.attacks.BruteForceAttack;
import CryptoCracker.core.attacks.DictionaryAttack;
import CryptoCracker.core.models.AttackResult;
import CryptoCracker.core.crypto.CryptoUtils;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.FileChooser;
import java.io.File;
import java.nio.file.Files;
import java.util.HexFormat;

public class MainController {
    
    @FXML private TextArea encryptedInput;
    @FXML private TextArea decryptedOutput;
    @FXML private ComboBox<String> algorithmCombo;
    @FXML private ComboBox<String> attackTypeCombo;
    @FXML private ComboBox<String> modeCombo;
    @FXML private TextField keySizeField;
    @FXML private TextField ivField;
    @FXML private ProgressBar progressBar;
    @FXML private Label statusLabel;
    @FXML private Button startButton;
    @FXML private Button stopButton;
    
    private BruteForceAttack bruteForceAttack;
    private DictionaryAttack dictionaryAttack;
    
    @FXML
    public void initialize() {
        // Initialize combo boxes
        algorithmCombo.getItems().addAll("DES", "AES", "3DES", "RSA");
        attackTypeCombo.getItems().addAll("Brute Force", "Dictionary Attack", "Known Plaintext");
        modeCombo.getItems().addAll("ECB", "CBC", "CFB", "OFB");
        
        algorithmCombo.setValue("AES");
        attackTypeCombo.setValue("Brute Force");
        modeCombo.setValue("CBC");
        
        stopButton.setDisable(true);
    }
    
    @FXML
    private void handleStartAttack() {
        String algorithm = algorithmCombo.getValue();
        String attackType = attackTypeCombo.getValue();
        String encryptedText = encryptedInput.getText().trim();
        
        if (encryptedText.isEmpty()) {
            showAlert("Error", "Please enter encrypted data");
            return;
        }
        
        try {
            byte[] encryptedData = CryptoUtils.hexToBytes(encryptedText);
            byte[] iv = CryptoUtils.hexToBytes(ivField.getText());
            
            startButton.setDisable(true);
            stopButton.setDisable(false);
            progressBar.setProgress(0);
            
            long startTime = System.currentTimeMillis();
            
            switch (attackType) {
                case "Brute Force":
                    bruteForceAttack = new BruteForceAttack();
                    var task = bruteForceAttack.bruteForceAES(
                        encryptedData, modeCombo.getValue(), iv, 
                        Integer.parseInt(keySizeField.getText()), 1000000L
                    );
                    
                    task.setOnSucceeded(e -> {
                        handleAttackResult(task.getValue(), startTime);
                    });
                    
                    task.setOnFailed(e -> {
                        statusLabel.setText("Attack failed: " + task.getException().getMessage());
                        resetButtons();
                    });
                    
                    progressBar.progressProperty().bind(task.progressProperty());
                    statusLabel.textProperty().bind(task.messageProperty());
                    
                    new Thread(task).start();
                    break;
                    
                case "Dictionary Attack":
                    // Similar implementation for dictionary attack
                    break;
            }
            
        } catch (Exception e) {
            showAlert("Error", "Invalid input: " + e.getMessage());
            resetButtons();
        }
    }
    
    @FXML
    private void handleStopAttack() {
        if (bruteForceAttack != null) {
            bruteForceAttack.stop();
        }
        if (dictionaryAttack != null) {
            dictionaryAttack.stop();
        }
        resetButtons();
        statusLabel.setText("Attack stopped by user");
    }
    
    @FXML
    private void handleLoadFile() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Open Encrypted File");
        File file = fileChooser.showOpenDialog(null);
        
        if (file != null) {
            try {
                byte[] fileContent = Files.readAllBytes(file.toPath());
                encryptedInput.setText(CryptoUtils.bytesToHex(fileContent));
            } catch (Exception e) {
                showAlert("Error", "Failed to read file: " + e.getMessage());
            }
        }
    }
    
    private void handleAttackResult(AttackResult result, long startTime) {
        result.setDuration(System.currentTimeMillis() - startTime);
        
        if (result.isSuccess()) {
            decryptedOutput.setText(result.getDecryptedText());
            statusLabel.setText(String.format(
                "Success! Key: %s, Attempts: %,d, Time: %.2fs",
                result.getKeyOrPassword(), result.getAttempts(), result.getDuration() / 1000.0
            ));
        } else {
            statusLabel.setText(String.format(
                "Failed after %,d attempts (%.2fs)",
                result.getAttempts(), result.getDuration() / 1000.0
            ));
        }
        
        resetButtons();
    }
    
    private void resetButtons() {
        startButton.setDisable(false);
        stopButton.setDisable(true);
        progressBar.progressProperty().unbind();
        progressBar.setProgress(0);
    }
    
    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setContentText(message);
        alert.showAndWait();
    }
}