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
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

import java.util.List;
import java.util.Locale;

public class CharacterController {

    @FXML private TextField nameField;
    @FXML private ComboBox<CharacterType> typeComboBox;
    @FXML private TextField levelField;

    @FXML private ComboBox<String> filterCombo;
    @FXML private Label nameCounter;
    @FXML private Label errorLabel;
    @FXML private Button saveButton;
    @FXML private Button deleteButton;

    @FXML private VBox characterContainer;
    @FXML private VBox emptyStateContainer;
    @FXML private Label emptyStateIcon;
    @FXML private Label emptyStateTitle;
    @FXML private Label emptyStateDescription;

    @FXML private Label totalCharactersLabel;
    @FXML private Label averageLevelLabel;
    @FXML private Label versionLabel;

    private final CharacterManager characterManager =
            new CharacterManager();

    private final VBox characterList = new VBox(12);

    private Character selectedCharacter;

    private static final String NORMAL_STYLE =
            "-fx-background-color: #1e293b;" +
            "-fx-background-radius: 12;" +
            "-fx-border-color: #334155;" +
            "-fx-border-radius: 12;" +
            "-fx-padding: 18;";

    private static final String HOVER_STYLE =
            "-fx-background-color: #29364b;" +
            "-fx-background-radius: 12;" +
            "-fx-border-color: #818cf8;" +
            "-fx-border-radius: 12;" +
            "-fx-padding: 18;";

    private static final String SELECTED_STYLE =
            "-fx-background-color: #312e81;" +
            "-fx-background-radius: 12;" +
            "-fx-border-color: #a5b4fc;" +
            "-fx-border-width: 2;" +
            "-fx-border-radius: 12;" +
            "-fx-padding: 18;";

    @FXML
    public void initialize() {

        typeComboBox.getItems().setAll(CharacterType.values());

        filterCombo.getItems().setAll(
                "Semua",
                "WARRIOR",
                "MAGE",
                "ARCHER"
        );

        filterCombo.setValue("Semua");

        characterContainer.getChildren().add(characterList);

        versionLabel.setText("CHARACTER MANAGER v0.8");

        // Listener untuk penghitung nama dan tombol Save.
        nameField.textProperty().addListener(
                (observable, oldValue, newValue) -> {

                    int length = newValue == null
                            ? 0 : newValue.length();

                    nameCounter.setText(length + "/20");

                    saveButton.setDisable(
                            newValue == null || newValue.trim().isEmpty()
                    );

                    errorLabel.setText("");
                }
        );

        nameCounter.setText("0/20");
        saveButton.setDisable(true);
        deleteButton.setDisable(true);

        refreshCharacterList();
        updateStatistics();
    }

    @FXML
    private void handleSave() {

        String name = nameField.getText();
        CharacterType type = typeComboBox.getValue();
        String levelText = levelField.getText();

        if (name == null || name.trim().isEmpty()) {
            showError("Nama karakter wajib diisi.");
            nameField.requestFocus();
            return;
        }

        if (type == null) {
            showError("Silakan pilih class karakter.");
            typeComboBox.requestFocus();
            return;
        }

        if (levelText == null || levelText.trim().isEmpty()) {
            showError("Level karakter wajib diisi.");
            levelField.requestFocus();
            return;
        }

        try {

            int level = Integer.parseInt(levelText.trim());

            Character character = new Character(
                    name.trim(),
                    type,
                    level
            );

            characterManager.addCharacter(character);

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

    @FXML
    private void handleReset() {
        resetForm();
    }

    // Mengosongkan form.
    private void resetForm() {

        nameField.clear();
        typeComboBox.getSelectionModel().clearSelection();
        levelField.clear();

        errorLabel.setText("");
        nameField.requestFocus();
    }

    // Tombol Escape untuk mengosongkan form.
    @FXML
    private void handleNameKey(KeyEvent event) {

        if (event.getCode() == KeyCode.ESCAPE) {
            resetForm();
            event.consume();
        }
    }

    // Filter karakter berdasarkan class.
    @FXML
    private void handleFilter() {

        selectedCharacter = null;
        deleteButton.setDisable(true);

        refreshCharacterList();
    }

    private List<Character> getFilteredCharacters() {

        String selectedFilter = filterCombo.getValue();

        if (selectedFilter == null ||
                selectedFilter.equals("Semua")) {

            return characterManager.getAllCharacters();
        }

        CharacterType type =
                CharacterType.valueOf(selectedFilter);

        return characterManager.findByType(type);
    }

    private void refreshCharacterList() {

        characterList.getChildren().clear();

        List<Character> characters = getFilteredCharacters();

        boolean isEmpty = characters.isEmpty();

        emptyStateContainer.setVisible(isEmpty);
        emptyStateContainer.setManaged(isEmpty);

        if (isEmpty) {
            emptyStateIcon.setText("⚔");
            emptyStateTitle.setText("No Heroes Yet");
            emptyStateDescription.setText(
                    "Belum ada karakter pada kategori ini."
            );
        }

        for (Character character : characters) {

            characterList.getChildren().add(
                    createCharacterCard(character)
            );
        }

        updateHeaderCount(characters.size());
    }

    // Menampilkan jumlah karakter sesuai filter.
    private void updateHeaderCount(int displayed) {

        int total = characterManager.getTotalCharacters();

        totalCharactersLabel.setText(
                displayed + " dari " + total + " karakter"
        );
    }

    private HBox createCharacterCard(Character character) {

        HBox card = new HBox(15);
        card.setAlignment(Pos.CENTER_LEFT);
        card.setStyle(NORMAL_STYLE);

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

        card.getChildren().add(details);

        // Event hover.
        card.setOnMouseEntered(event -> {

            if (selectedCharacter != character) {
                card.setStyle(HOVER_STYLE);
            }
        });

        card.setOnMouseExited(event -> {

            if (selectedCharacter != character) {
                card.setStyle(NORMAL_STYLE);
            }
        });

        // Event klik dan double-click.
        card.setOnMouseClicked(event -> {

            selectCharacter(character, card);

            if (event.getClickCount() == 2) {

                nameField.setText(character.getName());
                nameField.requestFocus();
                nameField.positionCaret(
                        nameField.getText().length()
                );
            }
        });

        if (selectedCharacter == character) {
            card.setStyle(SELECTED_STYLE);
        }

        return card;
    }

    // Memilih satu kartu karakter.
    private void selectCharacter(
            Character character,
            HBox selectedCard
    ) {

        selectedCharacter = character;

        for (javafx.scene.Node node :
                characterList.getChildren()) {

            if (node instanceof HBox) {
                node.setStyle(NORMAL_STYLE);
            }
        }

        selectedCard.setStyle(SELECTED_STYLE);
        deleteButton.setDisable(false);
    }

    // Menghapus karakter yang dipilih.
    @FXML
    private void handleDelete() {

        if (selectedCharacter == null) {
            return;
        }

        boolean removed = characterManager.removeCharacter(
                selectedCharacter.getName()
        );

        if (removed) {

            selectedCharacter = null;
            deleteButton.setDisable(true);

            refreshCharacterList();
            updateStatistics();
        }
    }

    private void updateStatistics() {

        int total = characterManager.getTotalCharacters();

        double average =
                characterManager.getAverageLevel();

        averageLevelLabel.setText(
                "AVERAGE LEVEL: " +
                String.format(Locale.US, "%.1f", average)
        );
    }

    private void showError(String message) {

        errorLabel.setText(message);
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
