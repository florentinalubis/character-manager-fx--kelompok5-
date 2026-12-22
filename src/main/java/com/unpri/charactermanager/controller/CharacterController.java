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
<<<<<<< HEAD
=======
import javafx.scene.input.MouseEvent;
>>>>>>> d0c26c5 (feat(controller): implement sprint 8 event handling)
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

<<<<<<< HEAD
=======
import java.util.LinkedHashMap;
>>>>>>> d0c26c5 (feat(controller): implement sprint 8 event handling)
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class CharacterController {

    @FXML private TextField nameField;
    @FXML private ComboBox<CharacterType> typeComboBox;
    @FXML private TextField levelField;
<<<<<<< HEAD

    @FXML private ComboBox<String> filterCombo;
    @FXML private Label nameCounter;
    @FXML private Label errorLabel;
    @FXML private Button saveButton;
    @FXML private Button deleteButton;

=======
    @FXML private ComboBox<String> filterCombo;
    @FXML private Button saveButton;
    @FXML private Label nameCounter;
    @FXML private Label errorLabel;
    @FXML private Label collectionCountLabel;
    @FXML private Label selectedStatusLabel;
>>>>>>> d0c26c5 (feat(controller): implement sprint 8 event handling)
    @FXML private VBox characterContainer;
    @FXML private VBox emptyStateContainer;
    @FXML private Label emptyStateIcon;
    @FXML private Label emptyStateTitle;
    @FXML private Label emptyStateDescription;
<<<<<<< HEAD

    @FXML private Label totalCharactersLabel;
    @FXML private Label averageLevelLabel;
    @FXML private Label versionLabel;

    private final CharacterManager characterManager =
            new CharacterManager();
=======
    @FXML private Label totalCharactersLabel;
    @FXML private Label averageLevelLabel;
    @FXML private Label versionLabel;
>>>>>>> d0c26c5 (feat(controller): implement sprint 8 event handling)

    private final CharacterManager characterManager = new CharacterManager();
    private final VBox characterList = new VBox(12);
    private final Map<String, HBox> cardsByName = new LinkedHashMap<>();
    private final Map<String, Button> deleteButtonsByName = new LinkedHashMap<>();
    private String selectedCharacterName;

    private static final String CARD_NORMAL =
            "-fx-background-color: #1e293b; -fx-background-radius: 12; "
          + "-fx-border-color: #334155; -fx-border-radius: 12; -fx-padding: 18;";
    private static final String CARD_HOVER =
            "-fx-background-color: #273449; -fx-background-radius: 12; "
          + "-fx-border-color: #818cf8; -fx-border-radius: 12; -fx-padding: 18;";
    private static final String CARD_SELECTED =
            "-fx-background-color: #312e81; -fx-background-radius: 12; "
          + "-fx-border-color: #a5b4fc; -fx-border-width: 2; "
          + "-fx-border-radius: 12; -fx-padding: 18;";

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
<<<<<<< HEAD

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
=======
        filterCombo.getItems().setAll("All", "WARRIOR", "MAGE", "ARCHER");
        filterCombo.setValue("All");

        nameField.textProperty().addListener((observable, oldValue, newValue) -> {
            String value = newValue == null ? "" : newValue;
            nameCounter.setText(value.length() + "/20");
            saveButton.setDisable(value.trim().isEmpty());
            errorLabel.setText("");
        });

        // Custom behavior: Enter pada field level menyimpan form.
        levelField.setOnAction(event -> handleSave());

        characterContainer.getChildren().add(characterList);
        versionLabel.setText("CHARACTER MANAGER v0.8 | SPRINT #8");
        selectedStatusLabel.setText("Belum ada karakter dipilih");
        saveButton.setDisable(true);
>>>>>>> d0c26c5 (feat(controller): implement sprint 8 event handling)

        refreshCharacterList();
        updateStatistics();
    }

    @FXML
    private void handleSave() {
<<<<<<< HEAD

        String name = nameField.getText();
        CharacterType type = typeComboBox.getValue();
        String levelText = levelField.getText();

        if (name == null || name.trim().isEmpty()) {
            showError("Nama karakter wajib diisi.");
=======
        String name = nameField.getText() == null ? "" : nameField.getText().trim();
        CharacterType type = typeComboBox.getValue();
        String levelText = levelField.getText();

        if (name.isEmpty()) {
            showError("Nama karakter wajib diisi.");
            nameField.requestFocus();
            return;
        }
        if (name.length() > 20) {
            showError("Nama karakter maksimal 20 karakter.");
>>>>>>> d0c26c5 (feat(controller): implement sprint 8 event handling)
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
<<<<<<< HEAD

            Character character = new Character(
                    name.trim(),
                    type,
                    level
            );

=======
            Character character = new Character(name, type, level);
>>>>>>> d0c26c5 (feat(controller): implement sprint 8 event handling)
            characterManager.addCharacter(character);

            resetForm();
            refreshCharacterList();
            updateStatistics();
<<<<<<< HEAD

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
=======
            showAlert(Alert.AlertType.INFORMATION, "Berhasil",
                    "Karakter berhasil ditambahkan.");
        } catch (NumberFormatException exception) {
            showError("Level harus berupa angka.");
            levelField.requestFocus();
        } catch (IllegalArgumentException exception) {
            showError(exception.getMessage());
>>>>>>> d0c26c5 (feat(controller): implement sprint 8 event handling)
        }
    }

    @FXML
    private void handleReset() {
        resetForm();
    }

<<<<<<< HEAD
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
=======
    private void resetForm() {
        nameField.clear();
        typeComboBox.getSelectionModel().clearSelection();
        levelField.clear();
        errorLabel.setText("");
        nameCounter.setText("0/20");
        saveButton.setDisable(true);
        nameField.requestFocus();
    }

    @FXML
    private void handleNameKey(KeyEvent event) {
        if (event.getCode() == KeyCode.ESCAPE) {
            resetForm();
            event.consume();
>>>>>>> d0c26c5 (feat(controller): implement sprint 8 event handling)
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

    @FXML
    private void handleFilter() {
        if (filterCombo == null || filterCombo.getValue() == null) {
            return;
        }
        selectedCharacterName = null;
        selectedStatusLabel.setText("Belum ada karakter dipilih");
        refreshCharacterList();
    }

    private void refreshCharacterList() {
        characterList.getChildren().clear();
        cardsByName.clear();
        deleteButtonsByName.clear();

        String selectedFilter = filterCombo == null ? "All" : filterCombo.getValue();
        CharacterType filterType = "All".equals(selectedFilter)
                ? null : CharacterType.valueOf(selectedFilter);
        List<Character> visibleCharacters = characterManager.findByType(filterType);
        int total = characterManager.getTotalCharacters();

        collectionCountLabel.setText(visibleCharacters.size() + " dari " + total + " karakter");

        boolean isEmpty = visibleCharacters.isEmpty();
        emptyStateContainer.setVisible(isEmpty);
        emptyStateContainer.setManaged(isEmpty);
        if (isEmpty) {
            emptyStateIcon.setText("⚔");
            emptyStateTitle.setText(total == 0 ? "No Heroes Yet" : "Tidak ada karakter");
            emptyStateDescription.setText(total == 0
                    ? "Tambahkan karakter pertamamu melalui form di sebelah kiri."
                    : "Tidak ada karakter untuk filter yang dipilih.");
        }

        for (Character character : visibleCharacters) {
            characterList.getChildren().add(createCharacterCard(character));
        }
        updateCardSelectionStyles();
    }

    private HBox createCharacterCard(Character character) {
        HBox card = new HBox(15);
        card.setAlignment(Pos.CENTER_LEFT);
<<<<<<< HEAD
        card.setStyle(NORMAL_STYLE);
=======
        card.setStyle(CARD_NORMAL);
>>>>>>> d0c26c5 (feat(controller): implement sprint 8 event handling)

        VBox details = new VBox(7);
        Label nameLabel = new Label(character.getName());
<<<<<<< HEAD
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
=======
        nameLabel.setStyle("-fx-text-fill: white; -fx-font-size: 18px; -fx-font-weight: bold;");
        Label typeLabel = new Label("CLASS: " + character.getType());
        typeLabel.setStyle("-fx-text-fill: #a5b4fc; -fx-font-size: 12px;");
        Label levelLabel = new Label("LEVEL: " + character.getLevel());
        levelLabel.setStyle("-fx-text-fill: #94a3b8; -fx-font-size: 12px;");
        details.getChildren().addAll(nameLabel, typeLabel, levelLabel);
        HBox.setHgrow(details, Priority.ALWAYS);

        Button deleteButton = new Button("DELETE");
        deleteButton.setDisable(true);
        deleteButton.setStyle("-fx-background-color: #dc2626; -fx-text-fill: white; "
                + "-fx-font-weight: bold; -fx-background-radius: 7; -fx-cursor: hand;");
        deleteButton.setOnMouseClicked(MouseEvent::consume);\n        deleteButton.setOnAction(event -> deleteSelectedCharacter(character.getName()));

        card.getChildren().addAll(details, deleteButton);
        cardsByName.put(character.getName(), card);
        deleteButtonsByName.put(character.getName(), deleteButton);

        card.setOnMouseEntered(event -> {
            if (!character.getName().equals(selectedCharacterName)) {
                card.setStyle(CARD_HOVER);
            }
        });
        card.setOnMouseExited(event -> {
            if (!character.getName().equals(selectedCharacterName)) {
                card.setStyle(CARD_NORMAL);
            }
        });
        card.setOnMouseClicked(event -> handleCardClick(event, character));
>>>>>>> d0c26c5 (feat(controller): implement sprint 8 event handling)

        return card;
    }

<<<<<<< HEAD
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
=======
    private void handleCardClick(MouseEvent event, Character character) {
        String name = character.getName();

        if (event.getClickCount() == 2) {
            selectedCharacterName = name;
            nameField.setText(name);
            nameField.requestFocus();
            nameField.positionCaret(nameField.getText().length());
        } else if (name.equals(selectedCharacterName)) {
            selectedCharacterName = null;
        } else {
            selectedCharacterName = name;
        }

        selectedStatusLabel.setText(selectedCharacterName == null
                ? "Belum ada karakter dipilih"
                : "Dipilih: " + selectedCharacterName);
        updateCardSelectionStyles();
    }

    private void updateCardSelectionStyles() {
        for (Map.Entry<String, HBox> entry : cardsByName.entrySet()) {
            boolean selected = entry.getKey().equals(selectedCharacterName);
            entry.getValue().setStyle(selected ? CARD_SELECTED : CARD_NORMAL);
            Button deleteButton = deleteButtonsByName.get(entry.getKey());
            if (deleteButton != null) {
                deleteButton.setDisable(!selected);
            }
        }
    }
>>>>>>> d0c26c5 (feat(controller): implement sprint 8 event handling)

    private void deleteSelectedCharacter(String name) {
        if (selectedCharacterName == null || !selectedCharacterName.equals(name)) {
            return;
        }
        boolean removed = characterManager.removeCharacter(name);
        if (removed) {
            selectedCharacterName = null;
            selectedStatusLabel.setText("Belum ada karakter dipilih");
            refreshCharacterList();
            updateStatistics();
        }
    }

    private void updateStatistics() {
        totalCharactersLabel.setText("TOTAL HEROES: " + characterManager.getTotalCharacters());
        averageLevelLabel.setText("AVERAGE LEVEL: "
                + String.format(Locale.US, "%.1f", characterManager.getAverageLevel()));
    }

    private void showError(String message) {
        errorLabel.setText(message);
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
