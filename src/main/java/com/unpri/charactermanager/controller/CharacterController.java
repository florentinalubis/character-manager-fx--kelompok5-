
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
import javafx.scene.control.TextFormatter;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

import java.util.List;
import java.util.Locale;
import java.util.HashMap;
import java.util.Map;

public class CharacterController {

    // =========================
    // VIEW COMPONENTS
    // =========================

    @FXML
    private TextField nameField;

    @FXML
    private ComboBox<CharacterType> typeComboBox;

    @FXML
    private TextField levelField;

    @FXML
    private ComboBox<String> filterCombo;

    @FXML
    private Label nameCounter;

    @FXML
    private Label errorLabel;

    @FXML
    private Label selectedStatusLabel;

    @FXML
    private Label collectionCountLabel;

    @FXML
    private Button saveButton;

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

    // =========================
    // MODEL
    // =========================

    private final CharacterManager characterManager =
            new CharacterManager();

    private final VBox characterList = new VBox(12);

    private String selectedCharacterName = null;

    private final Map<String, HBox> cardsByName =
            new HashMap<>();

    private final Map<String, Button> deleteButtonsByName =
            new HashMap<>();

    // =========================
    // CARD STYLES
    // =========================

    private static final String CARD_NORMAL =
            "-fx-background-color: #1e293b;" +
            "-fx-background-radius: 12;" +
            "-fx-border-color: #334155;" +
            "-fx-border-radius: 12;" +
            "-fx-padding: 18;";

    private static final String CARD_HOVER =
            "-fx-background-color: #334155;" +
            "-fx-background-radius: 12;" +
            "-fx-border-color: #818cf8;" +
            "-fx-border-radius: 12;" +
            "-fx-padding: 18;";

    private static final String CARD_SELECTED =
            "-fx-background-color: #312e81;" +
            "-fx-background-radius: 12;" +
            "-fx-border-color: #a5b4fc;" +
            "-fx-border-width: 2;" +
            "-fx-border-radius: 12;" +
            "-fx-padding: 18;";

    // =========================
    // INITIALIZE
    // =========================

    @FXML
    public void initialize() {

        typeComboBox.getItems().setAll(
                CharacterType.values()
        );

        filterCombo.getItems().clear();
        filterCombo.getItems().add("All");

        for (CharacterType type : CharacterType.values()) {
            filterCombo.getItems().add(type.name());
        }

        filterCombo.setValue("All");

        // Maksimal nama 20 karakter
        nameField.setTextFormatter(
                new TextFormatter<String>(change ->
                        change.getControlNewText().length() <= 20
                                ? change
                                : null
                )
        );

        // ChangeListener nama
        nameField.textProperty().addListener(
                (observable, oldValue, newValue) -> {

                    String value =
                            newValue == null ? "" : newValue;

                    nameCounter.setText(
                            value.length() + "/20"
                    );

                    saveButton.setDisable(
                            value.trim().isEmpty()
                    );

                    errorLabel.setText("");
                }
        );

        // Mini-challenge: Enter untuk menyimpan
        levelField.setOnAction(event -> handleSave());

        characterContainer.getChildren().add(characterList);

        versionLabel.setText("CHARACTER MANAGER v0.8");

        nameCounter.setText("0/20");
        saveButton.setDisable(true);

        refreshCharacterList();
        updateStatistics();
    }

    // =========================
    // SAVE CHARACTER
    // =========================

    @FXML
    private void handleSave() {

        String name = nameField.getText().trim();

        CharacterType type = typeComboBox.getValue();

        String levelText = levelField.getText().trim();

        if (!validateName(name)) {
            return;
        }

        if (type == null) {
            showError("Silakan pilih class karakter.");
            typeComboBox.requestFocus();
            return;
        }

        if (levelText.isEmpty()) {
            showError("Level karakter wajib diisi.");
            levelField.requestFocus();
            return;
        }

        try {

            int level = Integer.parseInt(levelText);

            if (level < 1 || level > 99) {
                showError(
                        "Level harus berada di antara 1 sampai 99."
                );
                levelField.requestFocus();
                return;
            }

            Character character =
                    new Character(name, type, level);

            characterManager.addCharacter(character);

            // Reset form setelah berhasil menyimpan
            resetForm();

            refreshCharacterList();
            updateStatistics();

            showAlert(
                    Alert.AlertType.INFORMATION,
                    "Berhasil",
                    "Karakter berhasil ditambahkan."
            );

        } catch (NumberFormatException e) {

            showError("Level harus berupa angka.");
            levelField.requestFocus();

        } catch (IllegalArgumentException e) {

            showError(e.getMessage());
        }
    }

    // =========================
    // NAME VALIDATION
    // =========================

    private boolean validateName(String name) {

        if (name == null || name.trim().isEmpty()) {
            showError("Nama karakter wajib diisi.");
            nameField.requestFocus();
            return false;
        }

        if (name.length() > 20) {
            showError("Nama maksimal 20 karakter.");
            nameField.requestFocus();
            return false;
        }

        if (characterManager.isNameTaken(name)) {
            showError("Nama karakter sudah digunakan.");
            nameField.requestFocus();
            return false;
        }

        return true;
    }

    // =========================
    // RESET FORM
    // =========================

    @FXML
    private void handleReset() {
        resetForm();
    }

    private void resetForm() {

        nameField.clear();

        typeComboBox.getSelectionModel()
                .clearSelection();

        levelField.clear();

        errorLabel.setText("");

        selectedCharacterName = null;

        selectedStatusLabel.setText(
                "Belum ada karakter dipilih"
        );

        nameCounter.setText("0/20");

        saveButton.setDisable(true);

        updateCardSelectionStyles();

        nameField.requestFocus();
    }

    // =========================
    // ESCAPE KEY EVENT
    // =========================

    @FXML
    private void handleNameKey(KeyEvent event) {

        if (event.getCode() == KeyCode.ESCAPE) {

            resetForm();

            event.consume();
        }
    }

    // =========================
    // FILTER ROLE
    // =========================

    @FXML
    private void handleFilter() {

        if (filterCombo == null ||
                filterCombo.getValue() == null) {
            return;
        }

        selectedCharacterName = null;

        selectedStatusLabel.setText(
                "Belum ada karakter dipilih"
        );

        refreshCharacterList();
    }

    // =========================
    // REFRESH CHARACTER LIST
    // =========================

    private void refreshCharacterList() {

        characterList.getChildren().clear();

        cardsByName.clear();
        deleteButtonsByName.clear();

        String selectedFilter = filterCombo.getValue();

        List<Character> visibleCharacters;

        if (selectedFilter == null ||
                selectedFilter.equals("All")) {

            visibleCharacters =
                    characterManager.getAllCharacters();

        } else {

            try {

                CharacterType type =
                        CharacterType.valueOf(selectedFilter);

                // Pencarian dilakukan oleh Model
                visibleCharacters =
                        characterManager.findByType(type);

            } catch (IllegalArgumentException e) {

                visibleCharacters =
                        characterManager.getAllCharacters();
            }
        }

        boolean isEmpty = visibleCharacters.isEmpty();

        emptyStateContainer.setVisible(isEmpty);
        emptyStateContainer.setManaged(isEmpty);

        if (isEmpty) {

            emptyStateIcon.setText("⚔");
            emptyStateTitle.setText("No Heroes Yet");

            emptyStateDescription.setText(
                    "Belum ada karakter pada filter ini."
            );
        }

        for (Character character : visibleCharacters) {

            characterList.getChildren().add(
                    createCharacterCard(character)
            );
        }

        collectionCountLabel.setText(
                visibleCharacters.size()
                        + " dari "
                        + characterManager.getTotalCharacters()
                        + " karakter"
        );
    }

    // =========================
    // CREATE CHARACTER CARD
    // =========================

    private HBox createCharacterCard(Character character) {

        String name = character.getName();

        HBox card = new HBox(15);

        card.setAlignment(Pos.CENTER_LEFT);

        card.setStyle(
                name.equals(selectedCharacterName)
                        ? CARD_SELECTED
                        : CARD_NORMAL
        );

        VBox details = new VBox(7);

        Label nameLabel = new Label(name);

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

        Button deleteButton = new Button("HAPUS");

        deleteButton.setStyle(
                "-fx-background-color: #dc2626;" +
                "-fx-text-fill: white;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 7;" +
                "-fx-cursor: hand;"
        );

        // Hapus hanya aktif saat kartu dipilih
        deleteButton.setDisable(
                !name.equals(selectedCharacterName)
        );

        deleteButton.setOnAction(event -> {

            handleDelete(name);

            event.consume();
        });

        card.getChildren().addAll(
                details,
                deleteButton
        );

        // Hover masuk
        card.setOnMouseEntered(event -> {

            if (!name.equals(selectedCharacterName)) {
                card.setStyle(CARD_HOVER);
            }
        });

        // Hover keluar
        card.setOnMouseExited(event -> {

            if (!name.equals(selectedCharacterName)) {
                card.setStyle(CARD_NORMAL);
            }
        });

        // Klik dan klik ganda
        card.setOnMouseClicked(event ->
                handleCardClick(event, character)
        );

        cardsByName.put(name, card);
        deleteButtonsByName.put(name, deleteButton);

        return card;
    }

    // =========================
    // CARD CLICK EVENT
    // =========================

    private void handleCardClick(
            MouseEvent event,
            Character character) {

        String name = character.getName();

        if (event.getClickCount() == 2) {

            selectedCharacterName = name;

            nameField.setText(name);

            nameField.requestFocus();

            nameField.positionCaret(
                    nameField.getText().length()
            );

        } else if (name.equals(selectedCharacterName)) {

            selectedCharacterName = null;

        } else {

            selectedCharacterName = name;
        }

        updateCardSelectionStyles();

        selectedStatusLabel.setText(
                selectedCharacterName == null
                        ? "Belum ada karakter dipilih"
                        : "Karakter dipilih: " +
                          selectedCharacterName
        );
    }

    // =========================
    // UPDATE CARD SELECTION
    // =========================

    private void updateCardSelectionStyles() {

        for (Map.Entry<String, HBox> entry :
                cardsByName.entrySet()) {

            boolean selected =
                    entry.getKey().equals(
                            selectedCharacterName
                    );

            entry.getValue().setStyle(
                    selected
                            ? CARD_SELECTED
                            : CARD_NORMAL
            );

            Button deleteButton =
                    deleteButtonsByName.get(entry.getKey());

            if (deleteButton != null) {
                deleteButton.setDisable(!selected);
            }
        }
    }

    // =========================
    // DELETE CHARACTER
    // =========================

    private void handleDelete(String name) {

        if (selectedCharacterName == null ||
                !selectedCharacterName.equals(name)) {
            return;
        }

        boolean removed =
                characterManager.removeCharacter(name);

        if (removed) {

            selectedCharacterName = null;

            selectedStatusLabel.setText(
                    "Belum ada karakter dipilih"
            );

            refreshCharacterList();
            updateStatistics();

            showAlert(
                    Alert.AlertType.INFORMATION,
                    "Berhasil",
                    "Karakter berhasil dihapus."
            );
        }
    }

    // =========================
    // STATISTICS
    // =========================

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

    // =========================
    // ERROR MESSAGE
    // =========================

    private void showError(String message) {
        errorLabel.setText(message);
    }

    // =========================
    // ALERT
    // =========================

    private void showAlert(
            Alert.AlertType type,
            String title,
            String message) {

        Alert alert = new Alert(type);

        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);

        alert.showAndWait();
    }
}
