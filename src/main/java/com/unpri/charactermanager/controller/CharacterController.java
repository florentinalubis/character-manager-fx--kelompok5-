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
<<<<<<< HEAD
=======
import javafx.scene.input.MouseEvent;
>>>>>>> d0c26c5 (feat(controller): implement sprint 8 event handling)
=======
>>>>>>> f3e5086 (feat: implement TP19 JavaFX event handling)
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

<<<<<<< HEAD
<<<<<<< HEAD
=======
import java.util.LinkedHashMap;
>>>>>>> d0c26c5 (feat(controller): implement sprint 8 event handling)
=======
>>>>>>> f3e5086 (feat: implement TP19 JavaFX event handling)
import java.util.List;
import java.util.Locale;

public class CharacterController {

<<<<<<< HEAD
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
=======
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

>>>>>>> f3e5086 (feat: implement TP19 JavaFX event handling)
    private final VBox characterList = new VBox(12);

    private HBox selectedCard;
    private Button selectedDeleteButton;
    private String selectedCharacterName;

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
<<<<<<< HEAD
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
=======
>>>>>>> f3e5086 (feat: implement TP19 JavaFX event handling)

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
<<<<<<< HEAD
        versionLabel.setText("CHARACTER MANAGER v0.8 | SPRINT #8");
        selectedStatusLabel.setText("Belum ada karakter dipilih");
        saveButton.setDisable(true);
>>>>>>> d0c26c5 (feat(controller): implement sprint 8 event handling)
=======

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
>>>>>>> f3e5086 (feat: implement TP19 JavaFX event handling)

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
<<<<<<< HEAD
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
=======
>>>>>>> f3e5086 (feat: implement TP19 JavaFX event handling)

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
<<<<<<< HEAD
            showError("Nama karakter maksimal 20 karakter.");
>>>>>>> d0c26c5 (feat(controller): implement sprint 8 event handling)
=======
            nameErrorLabel.setText(
                    "Nama maksimal 20 karakter."
            );
>>>>>>> f3e5086 (feat: implement TP19 JavaFX event handling)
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
<<<<<<< HEAD
<<<<<<< HEAD

            Character character = new Character(
                    name.trim(),
                    type,
                    level
            );

=======
            Character character = new Character(name, type, level);
>>>>>>> d0c26c5 (feat(controller): implement sprint 8 event handling)
=======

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

>>>>>>> f3e5086 (feat: implement TP19 JavaFX event handling)
            characterManager.addCharacter(character);

            refreshCharacterList();
            updateStatistics();
<<<<<<< HEAD
<<<<<<< HEAD
=======

            resetForm();
>>>>>>> f3e5086 (feat: implement TP19 JavaFX event handling)

            showAlert(
                    Alert.AlertType.INFORMATION,
                    "Berhasil",
                    "Karakter berhasil ditambahkan."
            );

        } catch (NumberFormatException e) {

<<<<<<< HEAD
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
=======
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
>>>>>>> f3e5086 (feat: implement TP19 JavaFX event handling)
        }
    }

    @FXML
    private void handleReset() {
        resetForm();
    }

<<<<<<< HEAD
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
=======
    // Reset form setelah Save atau tombol Escape.
>>>>>>> f3e5086 (feat: implement TP19 JavaFX event handling)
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
<<<<<<< HEAD
<<<<<<< HEAD
        card.setStyle(NORMAL_STYLE);
=======
        card.setStyle(CARD_NORMAL);
>>>>>>> d0c26c5 (feat(controller): implement sprint 8 event handling)
=======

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
>>>>>>> f3e5086 (feat: implement TP19 JavaFX event handling)

        VBox details = new VBox(7);

        Label nameLabel = new Label(character.getName());
<<<<<<< HEAD
<<<<<<< HEAD
=======

>>>>>>> f3e5086 (feat: implement TP19 JavaFX event handling)
        nameLabel.setStyle(
                "-fx-text-fill: white;" +
                "-fx-font-size: 18px;" +
                "-fx-font-weight: bold;"
        );

        Label typeLabel = new Label(
                "CLASS: " + character.getType()
        );
<<<<<<< HEAD
=======

>>>>>>> f3e5086 (feat: implement TP19 JavaFX event handling)
        typeLabel.setStyle(
                "-fx-text-fill: #a5b4fc;" +
                "-fx-font-size: 12px;"
        );

        Label levelLabel = new Label(
                "LEVEL: " + character.getLevel()
        );
<<<<<<< HEAD
=======

>>>>>>> f3e5086 (feat: implement TP19 JavaFX event handling)
        levelLabel.setStyle(
                "-fx-text-fill: #94a3b8;" +
                "-fx-font-size: 12px;"
        );

        details.getChildren().addAll(
                nameLabel,
                typeLabel,
                levelLabel
        );

<<<<<<< HEAD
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
=======
>>>>>>> f3e5086 (feat: implement TP19 JavaFX event handling)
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
<<<<<<< HEAD
        card.setOnMouseClicked(event -> handleCardClick(event, character));
>>>>>>> d0c26c5 (feat(controller): implement sprint 8 event handling)
=======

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
>>>>>>> f3e5086 (feat: implement TP19 JavaFX event handling)

        return card;
    }

<<<<<<< HEAD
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
=======
    private void selectCard(
            HBox card,
            Button deleteButton,
            Character character,
            String selectedStyle,
            String normalStyle
    ) {
>>>>>>> f3e5086 (feat: implement TP19 JavaFX event handling)

        // Kembalikan tampilan kartu sebelumnya.
        if (selectedCard != null) {
            selectedCard.setStyle(normalStyle);
        }

        if (selectedDeleteButton != null) {
            selectedDeleteButton.setDisable(true);
        }

<<<<<<< HEAD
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
=======
        selectedCard = card;
        selectedDeleteButton = deleteButton;
        selectedCharacterName = character.getName();
>>>>>>> f3e5086 (feat: implement TP19 JavaFX event handling)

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