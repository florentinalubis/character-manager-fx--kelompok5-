package com.unpri.charactermanager.model;

import java.util.ArrayList;
import java.util.List;

public class CharacterManager {

    private final List<Character> characters = new ArrayList<>();

    public void addCharacter(Character character) {

        if (character == null) {
            throw new IllegalArgumentException(
                    "Karakter tidak boleh null."
            );
        }

        if (isNameTaken(character.getName())) {
            throw new IllegalArgumentException(
                    "Nama karakter sudah digunakan."
            );
        }

        if (characters.size() >= 20) {
            throw new IllegalArgumentException(
                    "Jumlah karakter maksimal 20."
            );
        }

        characters.add(character);
    }

    public boolean isNameTaken(String name) {

        if (name == null || name.trim().isEmpty()) {
            return false;
        }

        return characters.stream().anyMatch(
                character -> character.getName()
                        .equalsIgnoreCase(name.trim())
        );
    }

    public Character findByName(String name) {

        if (name == null) {
            return null;
        }

        for (Character character : characters) {
            if (character.getName()
                    .equalsIgnoreCase(name.trim())) {
                return character;
            }
        }

        return null;
    }

    public boolean removeCharacter(String name) {

        if (name == null) {
            return false;
        }

        return characters.removeIf(
                character -> character.getName()
                        .equalsIgnoreCase(name.trim())
        );
    }

    // Mencari karakter berdasarkan tipe.
    // Jika type null, semua karakter dikembalikan.
    public List<Character> findByType(CharacterType type) {

        if (type == null) {
            return getAllCharacters();
        }

        List<Character> result = new ArrayList<>();

        for (Character character : characters) {
            if (character.getType() == type) {
                result.add(character);
            }
        }

        return result;
    }

    public int getTotalCharacters() {
        return characters.size();
    }

    public double getAverageLevel() {

        if (characters.isEmpty()) {
            return 0;
        }

        int total = 0;

        for (Character character : characters) {
            total += character.getLevel();
        }

        return (double) total / characters.size();
    }

    public List<Character> getAllCharacters() {
        return new ArrayList<>(characters);
    }
<<<<<<< HEAD
}
<<<<<<< HEAD
public List<Character> getAllCharacters() {
    return new ArrayList<>(characters);
}
public List<Character> findByType(CharacterType type) {
    if (type == null) {
        return getAllCharacters();
    }

    List<Character> result = new ArrayList<>();

    for (Character character : characters) {
        if (character.getType() == type) {
            result.add(character);
        }
    }

    return result;
}
}
=======
>>>>>>> ab1b8dd (feat(model): add character type filtering)
=======
}
>>>>>>> f3e5086 (feat: implement TP19 JavaFX event handling)
