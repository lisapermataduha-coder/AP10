import javax.swing.SwingUtilities;
import model.Character;
import model.CharacterManager;
import view.MainWindow;

public class Main {
    public static void main(String[] args) {
        CharacterManager manager = new CharacterManager();
        manager.addCharacter(new Character("Arjuna", "Warrior", 5));
        manager.addCharacter(new Character("Merlin", "Mage", 3));
        manager.addCharacter(new Character("Athena", "Archer", 4));

        SwingUtilities.invokeLater(() -> {
            MainWindow window = new MainWindow(manager);
            window.setVisible(true);
        });
    }
}