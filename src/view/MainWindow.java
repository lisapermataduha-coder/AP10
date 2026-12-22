package view;

import model.Character;
import model.CharacterManager;
import model.CharacterType;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class MainWindow extends JFrame {

    public MainWindow(CharacterManager characterManager) {
        setTitle("Character Manager — v0.5");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Panel utama dengan BorderLayout (4 wilayah terisi: NORTH, CENTER, EAST, SOUTH)
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(AppTheme.BACKGROUND);
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // 1. NORTH: Header (Judul)
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(AppTheme.BACKGROUND);

        JLabel titleLabel = new JLabel("My Characters");
        titleLabel.setFont(AppTheme.TITLE_FONT);
        titleLabel.setForeground(AppTheme.TEXT_COLOR);
        headerPanel.add(titleLabel, BorderLayout.WEST);

        mainPanel.add(headerPanel, BorderLayout.NORTH);

        // 2. CENTER: Daftar karakter dalam JScrollPane
        JPanel characterPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        characterPanel.setBackground(AppTheme.BACKGROUND);

        List<Character> characters = characterManager.getAllCharacters();
        for (Character character : characters) {
            characterPanel.add(createCharacterCard(character));
        }

        // Bungkus di NORTH supaya tinggi kartu tidak dipaksa melar saat jendela membesar
        JPanel wrapperPanel = new JPanel(new BorderLayout());
        wrapperPanel.setBackground(AppTheme.BACKGROUND);
        wrapperPanel.add(characterPanel, BorderLayout.NORTH);

        JScrollPane scrollPane = new JScrollPane(
                wrapperPanel,
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED,
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER
        );
        scrollPane.setPreferredSize(new Dimension(420, 280)); // <--- Wajib dari feedback dosen
        scrollPane.setBorder(null);
        scrollPane.getViewport().setBackground(AppTheme.BACKGROUND);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);

        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // 3. EAST: Legenda menggunakan BoxLayout Y_AXIS dari CharacterType.values()
        JPanel legendPanel = createLegendPanel();
        mainPanel.add(legendPanel, BorderLayout.EAST);

        // 4. SOUTH: Status bar versi v0.5
        JPanel statusBar = new JPanel(new BorderLayout());
        statusBar.setBackground(AppTheme.BACKGROUND);
        statusBar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, AppTheme.BORDER_COLOR),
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

        pack();
        setMinimumSize(new Dimension(520, 360));
        setLocationRelativeTo(null);
    }

    // Panel legenda menggunakan BoxLayout (Y_AXIS), strut, glue, dan CharacterType.values()
    private JPanel createLegendPanel() {
        JPanel legend = new JPanel();
        legend.setLayout(new BoxLayout(legend, BoxLayout.Y_AXIS));
        legend.setBackground(AppTheme.BACKGROUND);
        legend.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 0));

        JLabel legendTitle = new JLabel("Legenda Role");
        legendTitle.setFont(AppTheme.BADGE_FONT);
        legendTitle.setForeground(AppTheme.TEXT_COLOR);
        legendTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        legend.add(legendTitle);
        legend.add(Box.createVerticalStrut(8));

        for (CharacterType type : CharacterType.values()) {
            JLabel badge = createLegendBadge(type.name(), AppTheme.colorFor(type));
            badge.setAlignmentX(Component.LEFT_ALIGNMENT);
            legend.add(badge);
            legend.add(Box.createVerticalStrut(6));
        }

        // Mendorong semua item legenda tetap menempel di atas
        legend.add(Box.createVerticalGlue());

        return legend;
    }

    private JLabel createLegendBadge(String text, Color bgColor) {
        JLabel badge = new JLabel(" " + text + " ");
        badge.setOpaque(true);
        badge.setBackground(bgColor);
        badge.setForeground(AppTheme.TEXT_COLOR);
        badge.setFont(AppTheme.BADGE_FONT);
        badge.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(AppTheme.BADGE_BORDER_COLOR),
                BorderFactory.createEmptyBorder(3, 8, 3, 8)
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