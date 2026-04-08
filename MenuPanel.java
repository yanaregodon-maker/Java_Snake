import javax.swing.*;
import java.awt.*;

public class MenuPanel extends JPanel {
    public MenuPanel(GameWindow window) {
        setPreferredSize(new Dimension(600, 600));
        setBackground(Color.BLACK);
        setLayout(new GridBagLayout());

        JLabel title = new JLabel("SNAKE GAME");
        title.setForeground(Color.GREEN);
        title.setFont(new Font("Arial", Font.BOLD, 40));

        JButton playBtn = new JButton("PLAY");
        JButton scoreBtn = new JButton("HIGH SCORE");
        JButton quitBtn = new JButton("QUIT");

        playBtn.addActionListener(e -> window.showScreen("GAME"));
        scoreBtn.addActionListener(e -> JOptionPane.showMessageDialog (this, "HIGH SCORE: " +
SettingsManager.loadScore()));
        quitBtn.addActionListener(e -> System.exit(0));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0; gbc.insets = new Insets(10, 0, 10, 0);

        add (title, gbc);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        add(playBtn,gbc);
        add(scoreBtn,gbc);
        add(quitBtn,gbc);
    }
}