package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import model.Character;
import model.CharacterManager;

public class MainWindow extends JFrame {

    private static final String[] ROLES = {"Warrior", "Mage", "Archer"};

    private final CharacterManager manager;
    private JPanel cardsPanel;
    private JLabel countLabel;
    private JLabel statusLabel;

    public MainWindow(CharacterManager manager) {
        super("Character Manager v0.6");
        this.manager = manager;

        initComponents();

        pack();
        setMinimumSize(new Dimension(820, 420));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        getContentPane().setBackground(AppTheme.BACKGROUND);
        setLayout(new BorderLayout());

        add(createHeaderPanel(), BorderLayout.NORTH);
        add(new CharacterFormPanel(manager, this::refreshList), BorderLayout.WEST);
        add(createListArea(), BorderLayout.CENTER);
        add(createLegendPanel(), BorderLayout.EAST);
        add(createStatusPanel(), BorderLayout.SOUTH);

        refreshList();
    }

    private void refreshList() {
        cardsPanel.removeAll();
        for (Character c : manager.getAllCharacters()) {
            cardsPanel.add(createCharacterLabel(c));
        }
        cardsPanel.revalidate();
        cardsPanel.repaint();

        int total = manager.getTotalCharacters();
        countLabel.setText(total + " karakter");
        statusLabel.setText("Total: " + total + " karakter  |  Siap");
    }

    private JPanel createHeaderPanel() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(AppTheme.BACKGROUND);
        header.setBorder(BorderFactory.createEmptyBorder(16, 16, 8, 16));

        JLabel title = new JLabel("Character Manager");
        title.setFont(AppTheme.TITLE_FONT);
        title.setForeground(AppTheme.TEXT_COLOR);

        countLabel = new JLabel(" ");
        countLabel.setFont(AppTheme.NORMAL_FONT);
        countLabel.setForeground(AppTheme.GOLD);

        header.add(title, BorderLayout.WEST);
        header.add(countLabel, BorderLayout.EAST);
        return header;
    }

    private JScrollPane createListArea() {
        cardsPanel = new JPanel(new GridLayout(0, 1, 0, 8));
        cardsPanel.setBackground(AppTheme.BACKGROUND);

        JPanel holder = new JPanel(new BorderLayout());
        holder.setBackground(AppTheme.BACKGROUND);
        holder.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        holder.add(cardsPanel, BorderLayout.NORTH);

        JScrollPane scroll = new JScrollPane(holder);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(AppTheme.BACKGROUND);
        scroll.setPreferredSize(new Dimension(420, 280));
        return scroll;
    }

    private JLabel createCharacterLabel(Character c) {
        String info = c.getName() + " | " + c.getRole()
                    + " | Lv." + c.getLevel()
                    + " | HP:" + c.getHitPoints()
                    + " | ATK:" + c.getAttackPower();

        JLabel lbl = new JLabel(info);
        lbl.setFont(c.getLevel() >= AppTheme.GOLD_LEVEL_THRESHOLD ? AppTheme.LEVEL_FONT : AppTheme.NORMAL_FONT);
        lbl.setForeground(AppTheme.TEXT_COLOR);
        lbl.setBackground(AppTheme.colorFor(c.getRole()));
        lbl.setOpaque(true);
        lbl.setBorder(AppTheme.CARD_BORDER);
        lbl.setToolTipText("Role: " + c.getRole() + " | Level " + c.getLevel());
        lbl.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return lbl;
    }

    private JPanel createLegendPanel() {
        JPanel legend = new JPanel();
        legend.setLayout(new BoxLayout(legend, BoxLayout.Y_AXIS));
        legend.setBackground(AppTheme.BACKGROUND);
        legend.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 16));

        JLabel head = new JLabel("Legenda Role");
        head.setFont(AppTheme.NORMAL_FONT.deriveFont(Font.BOLD));
        head.setForeground(AppTheme.TEXT_COLOR);
        legend.add(head);
        legend.add(Box.createVerticalStrut(8));

        for (String role : ROLES) {
            JLabel chip = new JLabel(role);
            chip.setOpaque(true);
            chip.setBackground(AppTheme.colorFor(role));
            chip.setForeground(AppTheme.TEXT_COLOR);
            chip.setFont(AppTheme.NORMAL_FONT);
            chip.setBorder(AppTheme.CARD_BORDER);
            legend.add(chip);
            legend.add(Box.createVerticalStrut(6));
        }
        legend.add(Box.createVerticalGlue());
        return legend;
    }

    private JPanel createStatusPanel() {
        JPanel status = new JPanel(new FlowLayout(FlowLayout.LEFT, 16, 6));
        status.setBackground(new Color(232, 236, 241));

        statusLabel = new JLabel(" ");
        statusLabel.setFont(AppTheme.NORMAL_FONT);
        statusLabel.setForeground(AppTheme.TEXT_COLOR);
        status.add(statusLabel);
        return status;
    }
}