import javax.swing.*;
import java.awt.*;

public class GameWindow extends JFrame {
    private CardLayout cardLayout = new CardLayout();
    private JPanel mainPanel = new JPanel(cardLayout);

    public GameWindow() {
        setTitle("Java Snake - Regodon Reanna Edition");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        mainPanel.add(new MenuPanel(this), "MENU");
        mainPanel.add(new GamePanel(this), "GAME");

        add(mainPanel);
        pack();
        setLocationRelativeTo(null);
    }

    public void showScreen(String name) {
        cardLayout.show(mainPanel, name);
        
        if (name.equals("GAME")) {
            for (Component comp : mainPanel.getComponents()) {
                if (comp instanceof GamePanel) {
                    comp.requestFocusInWindow();
                    ((GamePanel) comp).startGame();
                }
            }
        }
    }

}