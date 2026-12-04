package model;

public class Character {
    private final String name;
    private final String role;
    private final int level;

    public Character(String name, String role, int level) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Nama tidak boleh kosong");
        }
        if (role == null || role.isBlank()) {
            throw new IllegalArgumentException("Role wajib dipilih");
        }
        if (level < 1 || level > 99) {
            throw new IllegalArgumentException("Level harus 1-99");
        }
        // Mini-Challenge (Bagian B): Aturan bisnis di Model
        if (role.equalsIgnoreCase("Mage") && level > 60) {
            throw new IllegalArgumentException("Level Mage maksimal 60");
        }

        this.name = name.trim();
        this.role = role.trim();
        this.level = level;
    }

    public String getName() {
        return name;
    }

    public String getRole() {
        return role;
    }

    public int getLevel() {
        return level;
    }

    public int getHitPoints() {
        switch (role.toLowerCase()) {
            case "warrior":
                return 120 + (level * 20);
            case "mage":
                return 80 + (level * 12);
            case "archer":
                return 100 + (level * 15);
            default:
                return 90 + (level * 10);
        }
    }

    public int getAttackPower() {
        switch (role.toLowerCase()) {
            case "warrior":
                return 25 + (level * 5);
            case "mage":
                return 35 + (level * 7);
            case "archer":
                return 30 + (level * 6);
            default:
                return 20 + (level * 4);
        }
    }
}