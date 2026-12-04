package model;

import java.util.ArrayList;
import java.util.List;

public class CharacterManager {
    private static final int MAX_CHARACTERS = 20;
    private final List<Character> characters = new ArrayList<>();

    public void addCharacter(Character character) {
        if (character == null) {
            throw new IllegalArgumentException("Karakter tidak boleh null");
        }
        // Validasi Tambahan 1 (Model): Batas maksimal 20 karakter di daftar
        if (characters.size() >= MAX_CHARACTERS) {
            throw new IllegalArgumentException("Daftar penuh (maksimal " + MAX_CHARACTERS + " karakter)");
        }
        if (isNameTaken(character.getName())) {
            throw new IllegalArgumentException("Nama sudah dipakai");
        }
        characters.add(character);
    }

    public boolean isNameTaken(String name) {
        if (name == null) {
            return false;
        }
        for (Character c : characters) {
            if (c.getName().equalsIgnoreCase(name.trim())) {
                return true;
            }
        }
        return false;
    }

    public List<Character> getAllCharacters() {
        return new ArrayList<>(characters);
    }

    public int getTotalCharacters() {
        return characters.size();
    }
}