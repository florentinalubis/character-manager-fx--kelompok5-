
package com.unpri.charactermanager.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Mengelola koleksi karakter dalam aplikasi Character Manager.
 */
public class CharacterManager {

    private final ArrayList<Character> characters;

    /**
     * Membuat pengelola karakter dengan daftar kosong.
     */
    public CharacterManager() {
        characters = new ArrayList<>();
    }

    /**
     * Menambahkan karakter jika belum ada nama yang sama.
     *
     * @param character karakter yang akan ditambahkan
     * @return true jika berhasil ditambahkan
     */
    public boolean addCharacter(Character character) {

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

        characters.add(character);
        return true;
    }

    /**
     * Memeriksa apakah nama karakter sudah digunakan.
     *
     * @param name nama yang diperiksa
     * @return true jika nama sudah digunakan
     */
    public boolean isNameTaken(String name) {

        if (name == null || name.trim().isEmpty()) {
            return false;
        }

        return characters.stream().anyMatch(character ->
            character.getName().equalsIgnoreCase(name.trim())
        );
    }

    /**
     * Mengambil semua karakter dalam bentuk salinan daftar.
     *
     * @return salinan daftar karakter
     */
    public List<Character> getAllCharacters() {
        return new ArrayList<>(characters);
    }

    /**
     * Mencari karakter berdasarkan nama.
     *
     * @param name nama karakter
     * @return karakter yang ditemukan atau null
     */
    public Character findByName(String name) {

        if (name == null) {
            return null;
        }

        return characters.stream()
            .filter(character ->
                character.getName().equalsIgnoreCase(name.trim())
            )
            .findFirst()
            .orElse(null);
    }

    /**
     * Mencari karakter berdasarkan tipe atau role.
     *
     * @param type tipe karakter, null berarti semua tipe
     * @return daftar karakter sesuai tipe
     */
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

    /**
     * Menghapus karakter berdasarkan nama.
     *
     * @param name nama karakter yang dihapus
     * @return true jika berhasil dihapus
     */
    public boolean removeCharacter(String name) {

        if (name == null || name.trim().isEmpty()) {
            return false;
        }

        return characters.removeIf(character ->
            character.getName().equalsIgnoreCase(name.trim())
        );
    }

    /**
     * Menghitung jumlah karakter.
     *
     * @return total karakter
     */
    public int getTotalCharacters() {
        return characters.size();
    }

    /**
     * Menghitung rata-rata level karakter.
     *
     * @return rata-rata level atau 0 jika daftar kosong
     */
    public double getAverageLevel() {

        if (characters.isEmpty()) {
            return 0.0;
        }

        return characters.stream()
            .mapToInt(Character::getLevel)
            .average()
            .orElse(0.0);
    }

    /**
     * Menghapus seluruh karakter.
     */
    public void clearAllCharacters() {
        characters.clear();
    }
}
