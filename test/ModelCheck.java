package com.unpri.charactermanager.model;

import java.util.List;

public class ModelCheck {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {

        System.out.println("====================================");
        System.out.println("   CHARACTER MANAGER MODEL CHECK");
        System.out.println("====================================");

        testValidCharacter();
        testEmptyName();
        testNameTooLong();
        testNullType();
        testInvalidLevel();
        testMageLevelLimit();
        testDuplicateName();
        testMaximumCharacters();
        testFindCharacter();
        testRemoveCharacter();
        testTotalCharacters();
        testAverageLevel();
        testGetAllCharactersCopy();

        System.out.println("\n====================================");
        System.out.println("HASIL PENGUJIAN");
        System.out.println("====================================");
        System.out.println("Berhasil : " + passed);
        System.out.println("Gagal    : " + failed);
        System.out.println("Total    : " + (passed + failed));

        if (failed == 0) {
            System.out.println("\nSEMUA TEST BERHASIL!");
        } else {
            System.out.println("\nADA TEST YANG GAGAL!");
        }
    }

    // 1. Karakter valid berhasil dibuat
    private static void testValidCharacter() {
        runTest("Karakter valid berhasil dibuat", () -> {
            Character character =
                new Character("Regnar", CharacterType.WARRIOR, 10);

            check(character.getName().equals("Regnar"));
            check(character.getType() == CharacterType.WARRIOR);
            check(character.getLevel() == 10);
        });
    }

    // 2. Nama kosong ditolak
    private static void testEmptyName() {
        runTest("Nama kosong ditolak", () -> {
            expectException(() ->
                new Character("   ", CharacterType.WARRIOR, 10)
            );
        });
    }

    // 3. Nama lebih dari 20 karakter ditolak
    private static void testNameTooLong() {
        runTest("Nama lebih dari 20 karakter ditolak", () -> {
            expectException(() ->
                new Character(
                    "NamaKarakterTerlaluPanjang",
                    CharacterType.WARRIOR,
                    10
                )
            );
        });
    }

    // 4. Role null ditolak
    private static void testNullType() {
        runTest("Role null ditolak", () -> {
            expectException(() ->
                new Character("Regnar", null, 10)
            );
        });
    }

    // 5. Level kurang dari 1 atau lebih dari 99 ditolak
    private static void testInvalidLevel() {
        runTest("Level di luar 1-99 ditolak", () -> {
            expectException(() ->
                new Character("Regnar", CharacterType.WARRIOR, 0)
            );

            expectException(() ->
                new Character("Regnar", CharacterType.WARRIOR, 100)
            );
        });
    }

    // 6. MAGE tidak boleh level di atas 60
    private static void testMageLevelLimit() {
        runTest("MAGE maksimal level 60", () -> {
            Character mage =
                new Character("Elara", CharacterType.MAGE, 60);

            check(mage.getLevel() == 60);

            expectException(() ->
                new Character("Elara", CharacterType.MAGE, 61)
            );
        });
    }

    // 7. Nama karakter tidak boleh duplikat
    private static void testDuplicateName() {
        runTest("Nama karakter duplikat ditolak", () -> {
            CharacterManager manager = new CharacterManager();

            manager.addCharacter(
                new Character("Regnar", CharacterType.WARRIOR, 10)
            );

            expectException(() ->
                manager.addCharacter(
                    new Character("regnar", CharacterType.MAGE, 15)
                )
            );

            check(manager.getTotalCharacters() == 1);
        });
    }

    // 8. Maksimal 20 karakter
    private static void testMaximumCharacters() {
        runTest("Maksimal 20 karakter", () -> {
            CharacterManager manager = new CharacterManager();

            for (int i = 1; i <= 20; i++) {
                manager.addCharacter(
                    new Character(
                        "Hero" + i,
                        CharacterType.WARRIOR,
                        10
                    )
                );
            }

            check(manager.getTotalCharacters() == 20);

            expectException(() ->
                manager.addCharacter(
                    new Character(
                        "Hero21",
                        CharacterType.ARCHER,
                        15
                    )
                )
            );
        });
    }

    // 9. Karakter bisa ditemukan berdasarkan nama
    private static void testFindCharacter() {
        runTest("Pencarian karakter berdasarkan nama", () -> {
            CharacterManager manager = new CharacterManager();

            Character regnar =
                new Character("Regnar", CharacterType.WARRIOR, 10);

            manager.addCharacter(regnar);

            Character result = manager.findByName("Regnar");

            check(result != null);
            check(result.getName().equals("Regnar"));

            check(manager.findByName("TidakAda") == null);
        });
    }

    // 10. Karakter bisa dihapus
    private static void testRemoveCharacter() {
        runTest("Karakter berhasil dihapus", () -> {
            CharacterManager manager = new CharacterManager();

            manager.addCharacter(
                new Character("Regnar", CharacterType.WARRIOR, 10)
            );

            boolean removed = manager.removeCharacter("Regnar");

            check(removed);
            check(manager.getTotalCharacters() == 0);
        });
    }

    // 11. Total karakter dihitung dengan benar
    private static void testTotalCharacters() {
        runTest("Total karakter dihitung dengan benar", () -> {
            CharacterManager manager = new CharacterManager();

            manager.addCharacter(
                new Character("Regnar", CharacterType.WARRIOR, 10)
            );

            manager.addCharacter(
                new Character("Elara", CharacterType.MAGE, 15)
            );

            manager.addCharacter(
                new Character("Kael", CharacterType.ARCHER, 3)
            );

            check(manager.getTotalCharacters() == 3);
        });
    }

    // 12. Rata-rata level dihitung dengan benar
    private static void testAverageLevel() {
        runTest("Rata-rata level dihitung dengan benar", () -> {
            CharacterManager manager = new CharacterManager();

            manager.addCharacter(
                new Character("Regnar", CharacterType.WARRIOR, 10)
            );

            manager.addCharacter(
                new Character("Elara", CharacterType.MAGE, 20)
            );

            manager.addCharacter(
                new Character("Kael", CharacterType.ARCHER, 30)
            );

            double average = manager.getAverageLevel();

            check(average == 20.0);
        });
    }

    // 13. getAllCharacters mengembalikan salinan list
    private static void testGetAllCharactersCopy() {
        runTest("getAllCharacters mengembalikan salinan list", () -> {
            CharacterManager manager = new CharacterManager();

            manager.addCharacter(
                new Character("Regnar", CharacterType.WARRIOR, 10)
            );

            List<Character> copy = manager.getAllCharacters();

            copy.clear();

            check(manager.getTotalCharacters() == 1);
        });
    }

    // Menjalankan test dan mencetak hasilnya
    private static void runTest(String testName, Runnable test) {
        try {
            test.run();
            passed++;

            System.out.println("[PASS] " + testName);

        } catch (Throwable error) {
            failed++;

            System.out.println("[FAIL] " + testName);
            System.out.println("       " + error.getMessage());
        }
    }

    // Memastikan kondisi benar
    private static void check(boolean condition) {
        if (!condition) {
            throw new AssertionError("Kondisi tidak terpenuhi.");
        }
    }

    // Memastikan program menghasilkan IllegalArgumentException
    private static void expectException(Runnable action) {
        try {
            action.run();

            throw new AssertionError(
                "IllegalArgumentException seharusnya terjadi."
            );

        } catch (IllegalArgumentException expected) {
            // Exception yang diharapkan berhasil ditangkap
        }
    }
}