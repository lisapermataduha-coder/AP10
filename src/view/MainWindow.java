package view;

import model.Character;
import model.CharacterManager;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class MainWindow extends JFrame {

    public MainWindow(CharacterManager characterManager) {
        setTitle("Character Manager — v0.5");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Panel utama dengan BorderLayout
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(AppTheme.BACKGROUND);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // 1. NORTH: Header (Judul di kiri, Legenda BoxLayout di kanan)
        JPanel headerPanel = new JPanel(new BorderLayout(10, 0));
        headerPanel.setBackground(AppTheme.BACKGROUND);

        JLabel titleLabel = new JLabel("My Characters");
        titleLabel.setFont(AppTheme.TITLE_FONT);
        titleLabel.setForeground(AppTheme.TEXT_COLOR);
        headerPanel.add(titleLabel, BorderLayout.WEST);

        JPanel legendPanel = createLegendPanel();
        headerPanel.add(legendPanel, BorderLayout.EAST);

        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // 2. CENTER: Daftar karakter dalam JScrollPane
        JPanel characterPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        characterPanel.setBackground(AppTheme.BACKGROUND);

        List<Character> characters = characterManager.getAllCharacters();
        for (Character character : characters) {
            characterPanel.add(createCharacterCard(character));
        }

        JScrollPane scrollPane = new JScrollPane(
                characterPanel,
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );
        scrollPane.setBorder(null);
        scrollPane.getViewport().setBackground(AppTheme.BACKGROUND);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // 3. SOUTH: Status bar versi v0.5
        JPanel statusBar = new JPanel(new BorderLayout());
        statusBar.setBackground(AppTheme.BACKGROUND);
        statusBar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(210, 215, 220)),
                BorderFactory.createEmptyBorder(8, 2, 0, 2)
        ));

        JLabel totalLabel = new JLabel("Total Karakter: " + characters.size());
        totalLabel.setFont(AppTheme.NORMAL_FONT);
        totalLabel.setForeground(AppTheme.TEXT_COLOR);

        JLabel versionLabel = new JLabel("v0.5");
        versionLabel.setFont(AppTheme.LEVEL_FONT);
        versionLabel.setForeground(AppTheme.TEXT_COLOR);

        statusBar.add(totalLabel, BorderLayout.WEST);
        statusBar.add(versionLabel, BorderLayout.EAST);

        mainPanel.add(statusBar, BorderLayout.SOUTH);

        add(mainPanel);

        // Ukuran awal jendela yang responsif
        setPreferredSize(new Dimension(620, 420));
        pack();
        setMinimumSize(new Dimension(500, 350));
        setLocationRelativeTo(null);
    }

    // Panel legenda menggunakan BoxLayout (X_AXIS)
    private JPanel createLegendPanel() {
        JPanel legend = new JPanel();
        legend.setLayout(new BoxLayout(legend, BoxLayout.X_AXIS));
        legend.setBackground(AppTheme.BACKGROUND);

        legend.add(createLegendBadge("Warrior", AppTheme.WARRIOR_COLOR));
        legend.add(Box.createRigidArea(new Dimension(8, 0)));
        legend.add(createLegendBadge("Mage", AppTheme.MAGE_COLOR));
        legend.add(Box.createRigidArea(new Dimension(8, 0)));
        legend.add(createLegendBadge("Archer", AppTheme.ARCHER_COLOR));

        return legend;
    }

    private JLabel createLegendBadge(String text, Color bgColor) {
        JLabel badge = new JLabel(" " + text + " ");
        badge.setOpaque(true);
        badge.setBackground(bgColor);
        badge.setForeground(AppTheme.TEXT_COLOR);
        badge.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 12));
        badge.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(200, 205, 210)),
                BorderFactory.createEmptyBorder(3, 6, 3, 6)
        ));
        return badge;
    }

    // Membuat kartu untuk setiap karakter
    private JPanel createCharacterCard(Character character) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

        card.setBackground(AppTheme.colorFor(character.getType()));
        card.setOpaque(true);
        card.setBorder(AppTheme.CARD_BORDER);

        JLabel nameLabel = new JLabel("Nama: " + character.getName());
        nameLabel.setFont(AppTheme.NORMAL_FONT);
        nameLabel.setForeground(AppTheme.TEXT_COLOR);

        JLabel roleLabel = new JLabel("Role: " + character.getType());
        roleLabel.setFont(AppTheme.NORMAL_FONT);
        roleLabel.setForeground(AppTheme.TEXT_COLOR);

        JLabel levelLabel = new JLabel("Level: " + character.getLevel());
        if (character.getLevel() >= AppTheme.GOLD_LEVEL_THRESHOLD) {
            levelLabel.setForeground(AppTheme.GOLD);
            levelLabel.setFont(AppTheme.LEVEL_FONT);
        } else {
            levelLabel.setForeground(AppTheme.TEXT_COLOR);
            levelLabel.setFont(AppTheme.NORMAL_FONT);
        }

        card.setToolTipText(
                character.getName()
                + " | Role: " + character.getType()
                + " | Level: " + character.getLevel()
        );

        card.add(nameLabel);
        card.add(roleLabel);
        card.add(levelLabel);

        return card;
    }
}