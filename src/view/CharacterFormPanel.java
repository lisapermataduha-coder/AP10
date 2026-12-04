package view;

import java.awt.BorderLayout;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.text.ParseException;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.border.Border;
import model.Character;
import model.CharacterManager;

public class CharacterFormPanel extends JPanel {

    private static final String[] ROLES = {"Warrior", "Mage", "Archer"};

    private final CharacterManager manager;
    private final Runnable onAdded;

    private final JTextField nameField = new JTextField(14);
    private final JComboBox<String> roleBox = new JComboBox<>(ROLES);
    private final JSpinner levelSpinner = new JSpinner(new SpinnerNumberModel(1, 1, 99, 1));
    private final JLabel messageLabel = new JLabel(" ");

    private final Border nameBorder;
    private final Border levelBorder;

    public CharacterFormPanel(CharacterManager manager, Runnable onAdded) {
        this.manager = manager;
        this.onAdded = onAdded;
        this.nameBorder = nameField.getBorder();
        this.levelBorder = levelSpinner.getBorder();

        setLayout(new BorderLayout());
        setBackground(AppTheme.BACKGROUND);
        setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 8));
        setPreferredSize(new Dimension(250, 0));

        JLabel title = new JLabel("Tambah Karakter");
        title.setFont(AppTheme.NORMAL_FONT.deriveFont(Font.BOLD, 16f));
        title.setForeground(AppTheme.TEXT_COLOR);

        messageLabel.setFont(AppTheme.NORMAL_FONT);

        JButton saveButton = new JButton("Simpan");
        saveButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        saveButton.addActionListener(e -> onSave());
        nameField.addActionListener(e -> onSave());

        JPanel rows = new JPanel(new GridLayout(0, 1, 0, 4));
        rows.setOpaque(false);
        rows.add(title);
        rows.add(makeLabel("Nama:", nameField));
        rows.add(nameField);
        rows.add(makeLabel("Role:", roleBox));
        rows.add(roleBox);
        rows.add(makeLabel("Level:", levelSpinner));
        rows.add(levelSpinner);
        rows.add(messageLabel);
        rows.add(saveButton);

        add(rows, BorderLayout.NORTH);
    }

    private JLabel makeLabel(String text, JComponent target) {
        JLabel label = new JLabel(text);
        label.setFont(AppTheme.NORMAL_FONT);
        label.setForeground(AppTheme.TEXT_COLOR);
        label.setLabelFor(target);
        return label;
    }

    private void onSave() {
        clearMessage();

        String name = nameField.getText().trim();
        String problem = validateName(name);
        if (problem != null) {
            showError(problem, nameField);
            nameField.requestFocusInWindow();
            return;
        }

        try {
            levelSpinner.commitEdit();
        } catch (ParseException ex) {
            showError("Level harus berupa angka", levelSpinner);
            levelSpinner.requestFocusInWindow();
            return;
        }

        String role = (String) roleBox.getSelectedItem();
        int level = (Integer) levelSpinner.getValue();

        try {
            manager.addCharacter(new Character(name, role, level));
        } catch (IllegalArgumentException ex) {
            showError(ex.getMessage(), levelSpinner);
            return;
        }

        nameField.setText("");
        roleBox.setSelectedIndex(0);
        levelSpinner.setValue(1);
        showSuccess("Tersimpan: " + name);
        nameField.requestFocusInWindow();
        onAdded.run();
    }

    private String validateName(String name) {
        if (name.isEmpty()) {
            return "Nama wajib diisi";
        }
        if (name.length() < 3 || name.length() > 20) {
            return "Nama harus 3-20 karakter";
        }
        if (!name.matches("[A-Za-z ]+")) {
            return "Nama hanya huruf dan spasi";
        }
        // Validasi Tambahan 2 (View): Melarang spasi ganda di tengah nama
        if (name.contains("  ")) {
            return "Nama tidak boleh spasi ganda";
        }
        if (manager.isNameTaken(name)) {
            return "Nama sudah dipakai";
        }
        return null;
    }

    private void showError(String text, JComponent source) {
        messageLabel.setText(text);
        messageLabel.setForeground(AppTheme.ERROR);
        source.setBorder(BorderFactory.createLineBorder(AppTheme.ERROR, 2));
    }

    private void showSuccess(String text) {
        messageLabel.setText(text);
        messageLabel.setForeground(AppTheme.SUCCESS);
    }

    private void clearMessage() {
        messageLabel.setText(" ");
        nameField.setBorder(nameBorder);
        levelSpinner.setBorder(levelBorder);
    }
}