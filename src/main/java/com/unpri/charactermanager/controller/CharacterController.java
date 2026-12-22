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
    private Label nameErrorLabel;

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

    @FXML
    private Label collectionCountLabel;

    @FXML
    private Label selectionStatusLabel;

    private final CharacterManager characterManager =
            new CharacterManager();

    private final VBox characterList = new VBox(12);

    private HBox selectedCard;
    private Button selectedDeleteButton;
    private String selectedCharacterName;

    @FXML
    public void initialize() {

        typeComboBox.getItems().setAll(
                CharacterType.values()
        );

        filterCombo.getItems().setAll(
                "Semua",
                "WARRIOR",
                "MAGE",
                "ARCHER"
        );

        filterCombo.setValue("Semua");

        characterContainer.getChildren().add(characterList);

        versionLabel.setText("CHARACTER MANAGER TP19");

        selectionStatusLabel.setText(
                "Belum ada karakter yang dipilih."
        );

        // Mengatur penghitung dan validasi nama.
        nameField.textProperty().addListener(
                (observable, oldValue, newValue) ->
                        updateNameCounter(newValue)
        );

        // Tombol Enter pada level akan menjalankan Save.
        levelField.setOnAction(event -> handleSave());

        updateNameCounter(nameField.getText());

        refreshCharacterList();
        updateStatistics();
    }

    private void updateNameCounter(String name) {

        if (name == null) {
            name = "";
        }

        nameCounter.setText(
                name.length() + "/20"
        );

        boolean invalid =
                name.trim().isEmpty() || name.length() > 20;

        saveButton.setDisable(invalid);

        // Error dihapus saat pengguna mulai mengetik.
        nameErrorLabel.setText("");
    }

    @FXML
    private void handleSave() {

        String name = nameField.getText();

        if (name == null || name.trim().isEmpty()) {
            nameErrorLabel.setText(
                    "Nama karakter wajib diisi."
            );
            nameField.requestFocus();
            return;
        }

        name = name.trim();

        if (name.length() > 20) {
            nameErrorLabel.setText(
                    "Nama maksimal 20 karakter."
            );
            nameField.requestFocus();
            return;
        }

        CharacterType type = typeComboBox.getValue();

        if (type == null) {
            showAlert(
                    Alert.AlertType.WARNING,
                    "Validasi",
                    "Silakan pilih class karakter."
            );
            typeComboBox.requestFocus();
            return;
        }

        String levelText = levelField.getText();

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
                    new Character(name, type, level);

            characterManager.addCharacter(character);

            refreshCharacterList();
            updateStatistics();

            resetForm();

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
        resetForm();
    }

    // Reset form setelah Save atau tombol Escape.
    private void resetForm() {

        nameField.clear();
        typeComboBox.getSelectionModel().clearSelection();
        levelField.clear();

        nameErrorLabel.setText("");
        nameField.requestFocus();
    }

    // Event keyboard Escape pada kolom nama.
    @FXML
    private void handleNameKey(KeyEvent event) {

        if (event.getCode() == KeyCode.ESCAPE) {
            resetForm();
            event.consume();
        }
    }

    // Filter karakter berdasarkan tipe.
    @FXML
    private void handleFilter() {

        selectedCard = null;
        selectedDeleteButton = null;
        selectedCharacterName = null;

        selectionStatusLabel.setText(
                "Belum ada karakter yang dipilih."
        );

        refreshCharacterList();
    }

    private void refreshCharacterList() {

        characterList.getChildren().clear();

        String selectedFilter = filterCombo.getValue();

        List<Character> characters;

        if (selectedFilter == null
                || selectedFilter.equals("Semua")) {

            characters = characterManager.getAllCharacters();

        } else {

            CharacterType type =
                    CharacterType.valueOf(selectedFilter);

            // Pencarian filter dilakukan oleh Model.
            characters = characterManager.findByType(type);
        }

        int total = characterManager.getTotalCharacters();

        collectionCountLabel.setText(
                characters.size() + " dari " + total + " karakter"
        );

        boolean isEmpty = characters.isEmpty();

        emptyStateContainer.setVisible(isEmpty);
        emptyStateContainer.setManaged(isEmpty);

        if (isEmpty) {

            emptyStateIcon.setText("⚔");
            emptyStateTitle.setText("No Heroes Yet");

            emptyStateDescription.setText(
                    "Tidak ada karakter yang sesuai dengan filter."
            );
        }

        for (Character character : characters) {

            HBox card = createCharacterCard(character);

            characterList.getChildren().add(card);
        }
    }

    private HBox createCharacterCard(Character character) {

        HBox card = new HBox(15);

        card.setAlignment(Pos.CENTER_LEFT);

        String normalStyle =
                "-fx-background-color: #1e293b;" +
                "-fx-background-radius: 12;" +
                "-fx-border-color: #334155;" +
                "-fx-border-radius: 12;" +
                "-fx-padding: 18;";

        String hoverStyle =
                "-fx-background-color: #334155;" +
                "-fx-background-radius: 12;" +
                "-fx-border-color: #818cf8;" +
                "-fx-border-radius: 12;" +
                "-fx-padding: 18;";

        String selectedStyle =
                "-fx-background-color: #312e81;" +
                "-fx-background-radius: 12;" +
                "-fx-border-color: #818cf8;" +
                "-fx-border-width: 2;" +
                "-fx-border-radius: 12;" +
                "-fx-padding: 18;";

        card.setStyle(normalStyle);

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

        deleteButton.setDisable(true);

        deleteButton.setStyle(
                "-fx-background-color: #dc2626;" +
                "-fx-text-fill: white;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 7;" +
                "-fx-cursor: hand;"
        );

        // Memilih kartu.
        card.setOnMouseClicked(event -> {

            selectCard(
                    card,
                    deleteButton,
                    character,
                    selectedStyle,
                    normalStyle
            );

            // Double-click mengisi kolom nama.
            if (event.getClickCount() == 2) {
                nameField.setText(character.getName());
                nameField.requestFocus();
                nameField.positionCaret(
                        nameField.getText().length()
                );
            }
        });

        // Hover tidak menimpa warna kartu terpilih.
        card.setOnMouseEntered(event -> {

            if (card != selectedCard) {
                card.setStyle(hoverStyle);
            }
        });

        card.setOnMouseExited(event -> {

            if (card != selectedCard) {
                card.setStyle(normalStyle);
            }
        });

        // Delete hanya aktif untuk kartu yang dipilih.
        deleteButton.setOnAction(event -> {

            if (card != selectedCard) {
                return;
            }

            boolean removed =
                    characterManager.removeCharacter(
                            character.getName()
                    );

            if (removed) {

                selectedCard = null;
                selectedDeleteButton = null;
                selectedCharacterName = null;

                selectionStatusLabel.setText(
                        "Karakter berhasil dihapus."
                );

                refreshCharacterList();
                updateStatistics();
            }
        });

        card.getChildren().addAll(
                details,
                deleteButton
        );

        return card;
    }

    private void selectCard(
            HBox card,
            Button deleteButton,
            Character character,
            String selectedStyle,
            String normalStyle
    ) {

        // Kembalikan tampilan kartu sebelumnya.
        if (selectedCard != null) {
            selectedCard.setStyle(normalStyle);
        }

        if (selectedDeleteButton != null) {
            selectedDeleteButton.setDisable(true);
        }

        selectedCard = card;
        selectedDeleteButton = deleteButton;
        selectedCharacterName = character.getName();

        selectedCard.setStyle(selectedStyle);
        selectedDeleteButton.setDisable(false);

        selectionStatusLabel.setText(
                "Dipilih: " + selectedCharacterName
        );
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