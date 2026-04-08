import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class GamePanel extends JPanel implements ActionListener {
    private final int TILE_SIZE = 25;
    private Timer timer;
    private SnakeEntity snake;
    private Point food;
    private GameWindow window;
    private int score = 0;

    public GamePanel (GameWindow window) {
        this.window = window;
        setPreferredSize(new Dimension(600, 600));
        setBackground(Color.DARK_GRAY);
        setFocusable(true);

        addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent e) {
                int key =  e.getKeyCode();
                if (key == KeyEvent.VK_UP && snake.direction != 'D') snake.direction = 'U';
                if (key == KeyEvent.VK_DOWN && snake.direction != 'U') snake.direction = 'D';
                if (key == KeyEvent.VK_LEFT && snake.direction != 'R') snake.direction = 'L';
                if (key == KeyEvent.VK_RIGHT && snake.direction != 'L') snake.direction = 'R';
            }
        });
    }

    public void startGame() {
        snake = new SnakeEntity();
        spawnFood();
        score = 0;
        if (timer != null) timer.stop();
        timer = new Timer(150, this);
        timer.start();
    }
    private void spawnFood() {
        Random r = new Random();
        food = new Point(r.nextInt(24), r.nextInt(24));
    }

    @Override 
    public void actionPerformed(ActionEvent e) {
        snake.move();
        checkCollision();
        repaint();
    }

    private void checkCollision() {
        Point head = snake.body.get(0);

        if (head.x <0 || head.x >= 24 || head.y < 0 || head.y >= 24) gameOver();

        for (int i = 1; i < snake.body.size(); i++) {
            if (head.equals(snake.body.get(i))) gameOver();
        }

        if (head.equals(food)) {
            snake.body.add(new Point(food));
            score++;
            spawnFood();
        }
    }

    private void gameOver() {
        timer.stop();
        SettingsManager.saveScore(score);
        JOptionPane.showMessageDialog(this, "Game Over! Score: " + score);
        window.showScreen("MENU");
    }

    @Override 
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(Color.RED);
        g.fillOval(food.x * TILE_SIZE, food.y * TILE_SIZE, TILE_SIZE, TILE_SIZE);

        g.setColor(Color.GREEN);
        for (Point p : snake.body) {
            g.fillRect(p.x * TILE_SIZE, p.y * TILE_SIZE, TILE_SIZE - 1, TILE_SIZE - 1);
        }
    }
}