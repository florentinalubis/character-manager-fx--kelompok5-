package com.unpri.charactermanager.controller;

import com.unpri.charactermanager.model.Character;
import com.unpri.charactermanager.model.CharacterManager;
import com.unpri.charactermanager.model.CharacterType;

import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

import java.util.Locale;

public class CharacterController {

    @FXML
    private TextField nameField;

    @FXML
    private ComboBox<CharacterType> typeComboBox;

    @FXML
    private TextField levelField;

    @FXML
    private VBox characterContainer;

    @FXML
    private VBox emptyStateContainer;

    @FXML
    private Label emptyStateIcon;

    @FXML
    private Label emptyStateTitle;

    @FXML
    private Label emptyStateDescription;

    @FXML
    private Label totalCharactersLabel;

    @FXML
    private Label averageLevelLabel;

    @FXML
    private Label versionLabel;

    private final CharacterManager characterManager =
            new CharacterManager();

    private final VBox characterList = new VBox(12);

    @FXML
    public void initialize() {

        typeComboBox.getItems().setAll(CharacterType.values());

        // Membuat area daftar karakter
        characterContainer.getChildren().add(characterList);

        versionLabel.setText("CHARACTER MANAGER v1.0");

        refreshCharacterList();
        updateStatistics();
    }

    @FXML
    private void handleSave() {

        String name = nameField.getText();
        CharacterType type = typeComboBox.getValue();
        String levelText = levelField.getText();

        if (name == null || name.trim().isEmpty()) {
            showAlert(
                    Alert.AlertType.WARNING,
                    "Validasi",
                    "Nama karakter wajib diisi."
            );
            nameField.requestFocus();
            return;
        }

        if (name.trim().length() < 3 || name.trim().length() > 30) {
    showAlert(
        Alert.AlertType.WARNING,
        "Validasi Nama",
        "Nama karakter harus terdiri dari 3 sampai 30 karakter."
    );
    nameField.requestFocus();
    return;
}

if (!name.trim().matches("[\\p{L}][\\p{L} '-]*")) {
    showAlert(
        Alert.AlertType.WARNING,
        "Validasi Nama",
        "Nama hanya boleh berisi huruf, spasi, tanda hubung, dan apostrof."
    );
    nameField.requestFocus();
    return;
}

        if (type == null) {
            showAlert(
                    Alert.AlertType.WARNING,
                    "Validasi",
                    "Silakan pilih class karakter."
            );
            typeComboBox.requestFocus();
            return;
        }

        if (levelText == null || levelText.trim().isEmpty()) {
            showAlert(
                    Alert.AlertType.WARNING,
                    "Validasi",
                    "Level karakter wajib diisi."
            );
            levelField.requestFocus();
            return;
        }

        try {

            int level = Integer.parseInt(levelText.trim());

            if (level < 1 || level > 99) {
                showAlert(
                        Alert.AlertType.WARNING,
                        "Validasi Level",
                        "Level harus berada di antara 1 sampai 99."
                );
                levelField.requestFocus();
                return;
            }

            Character character =
                    new Character(name.trim(), type, level);

            characterManager.addCharacter(character);

            refreshCharacterList();
            updateStatistics();
            clearForm();

            showAlert(
                    Alert.AlertType.INFORMATION,
                    "Berhasil",
                    "Karakter berhasil ditambahkan."
            );

        } catch (NumberFormatException e) {

            showAlert(
                    Alert.AlertType.ERROR,
                    "Kesalahan",
                    "Level harus berupa angka."
            );

            levelField.requestFocus();

        } catch (IllegalArgumentException e) {

            showAlert(
                    Alert.AlertType.ERROR,
                    "Gagal Menambahkan",
                    e.getMessage()
            );
        }
    }

    @FXML
    private void handleReset() {

        clearForm();
    }

    private void clearForm() {

        nameField.clear();
        typeComboBox.getSelectionModel().clearSelection();
        levelField.clear();

        nameField.requestFocus();
    }

    private void refreshCharacterList() {

        characterList.getChildren().clear();

        boolean isEmpty =
                characterManager.getTotalCharacters() == 0;

        emptyStateContainer.setVisible(isEmpty);
        emptyStateContainer.setManaged(isEmpty);

        if (isEmpty) {
            emptyStateIcon.setText("⚔");
            emptyStateTitle.setText("No Heroes Yet");
            emptyStateDescription.setText(
                    "Tambahkan karakter pertamamu melalui form di sebelah kiri."
            );
        }

        for (Character character :
                characterManager.getAllCharacters()) {

            characterList.getChildren().add(
                    createCharacterCard(character)
            );
        }
    }

    private HBox createCharacterCard(Character character) {

        HBox card = new HBox(15);

        card.setAlignment(Pos.CENTER_LEFT);

        card.setStyle(
                "-fx-background-color: #1e293b;" +
                "-fx-background-radius: 12;" +
                "-fx-border-color: #334155;" +
                "-fx-border-radius: 12;" +
                "-fx-padding: 18;"
        );

        VBox details = new VBox(7);

        Label nameLabel = new Label(character.getName());

        nameLabel.setStyle(
                "-fx-text-fill: white;" +
                "-fx-font-size: 18px;" +
                "-fx-font-weight: bold;"
        );

        Label typeLabel = new Label(
                "CLASS: " + character.getType()
        );

        typeLabel.setStyle(
                "-fx-text-fill: #a5b4fc;" +
                "-fx-font-size: 12px;"
        );

        Label levelLabel = new Label(
                "LEVEL: " + character.getLevel()
        );

        levelLabel.setStyle(
                "-fx-text-fill: #94a3b8;" +
                "-fx-font-size: 12px;"
        );

        details.getChildren().addAll(
                nameLabel,
                typeLabel,
                levelLabel
        );

        HBox.setHgrow(details, Priority.ALWAYS);

        Button deleteButton = new Button("DELETE");

        deleteButton.setStyle(
                "-fx-background-color: #dc2626;" +
                "-fx-text-fill: white;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 7;" +
                "-fx-cursor: hand;"
        );

        deleteButton.setOnAction(event -> {

            boolean removed =
                    characterManager.removeCharacter(
                            character.getName()
                    );

            if (removed) {
                refreshCharacterList();
                updateStatistics();
            }
        });

        card.getChildren().addAll(details, deleteButton);

        return card;
    }

    private void updateStatistics() {

        int total =
                characterManager.getTotalCharacters();

        double average =
                characterManager.getAverageLevel();

        totalCharactersLabel.setText(
                "TOTAL HEROES: " + total
        );

        averageLevelLabel.setText(
                "AVERAGE LEVEL: " +
                String.format(Locale.US, "%.1f", average)
        );
    }

    private void showAlert(
            Alert.AlertType type,
            String title,
            String message
    ) {

        Alert alert = new Alert(type);

        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();
    }
}