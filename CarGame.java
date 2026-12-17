
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class CarGame extends JPanel implements ActionListener, KeyListener {

    Timer timer;
    Random random = new Random();

    int playerX = 175;
    int playerY = 450;

    int enemyX = 100;
    int enemyY = -100;

    int enemy2X = 250;
    int enemy2Y = -400;

    int speed = 5;
    int score = 0;

    boolean gameOver = false;

    public CarGame() {

        setPreferredSize(new Dimension(400, 600));
        setBackground(Color.GRAY);

        addKeyListener(this);
        setFocusable(true);

        timer = new Timer(30, this);
        timer.start();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(Color.DARK_GRAY);
        g.fillRect(50, 0, 300, 600);

        g.setColor(Color.WHITE);
        g.fillRect(45, 0, 5, 600);
        g.fillRect(350, 0, 5, 600);

        g.setColor(Color.YELLOW);

        for (int i = 0; i < 600; i += 100) {
            g.fillRect(195, (i + score * 5) % 600, 10, 50);
        }

        drawCar(g, playerX, playerY, Color.BLUE);

        drawCar(g, enemyX, enemyY, Color.RED);
        drawCar(g, enemy2X, enemy2Y, Color.ORANGE);

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 10, 30);

        if (gameOver) {
            g.setColor(Color.BLACK);
            g.fillRect(50, 220, 300, 150);

            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 30));
            g.drawString("GAME OVER", 105, 270);

            g.setFont(new Font("Arial", Font.PLAIN, 18));
            g.drawString("Score: " + score, 155, 310);
            g.drawString("Press SPACE to Restart", 85, 345);
        }
    }

    public void drawCar(Graphics g, int x, int y, Color color) {

        g.setColor(Color.BLACK);

        g.fillRect(x - 5, y + 10, 10, 20);
        g.fillRect(x + 35, y + 10, 10, 20);
        g.fillRect(x - 5, y + 55, 10, 20);
        g.fillRect(x + 35, y + 55, 10, 20);

        g.setColor(color);
        g.fillRoundRect(x, y, 40, 80, 10, 10);

        g.setColor(Color.CYAN);
        g.fillRect(x + 7, y + 12, 26, 18);
        g.fillRect(x + 7, y + 50, 26, 15);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (!gameOver) {

            enemyY += speed;
            enemy2Y += speed;

            if (enemyY > 600) {
                enemyY = -100;
                enemyX = 70 + random.nextInt(250);
                score++;
            }

            if (enemy2Y > 600) {
                enemy2Y = -100;
                enemy2X = 70 + random.nextInt(250);
                score++;
            }

            if (score % 10 == 0 && score > 0) {
                speed = Math.min(12, 5 + score / 10);
            }

            Rectangle player = new Rectangle(
                playerX, playerY, 40, 80
            );

            Rectangle enemy1 = new Rectangle(
                enemyX, enemyY, 40, 80
            );

            Rectangle enemy2 = new Rectangle(
                enemy2X, enemy2Y, 40, 80
            );

            if (player.intersects(enemy1) ||
                player.intersects(enemy2)) {
                gameOver = true;
            }
        }

        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {

        int key = e.getKeyCode();

        if (!gameOver) {

            if (key == KeyEvent.VK_LEFT && playerX > 60) {
                playerX -= 20;
            }

            if (key == KeyEvent.VK_RIGHT && playerX < 300) {
                playerX += 20;
            }

        } else if (key == KeyEvent.VK_SPACE) {
            restartGame();
        }
    }

    public void restartGame() {

        playerX = 175;

        enemyY = -100;
        enemy2Y = -400;

        enemyX = 100;
        enemy2X = 250;

        score = 0;
        speed = 5;

        gameOver = false;

        repaint();
    }

    @Override
    public void keyReleased(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}

    public static void main(String[] args) {

        JFrame frame = new JFrame("Car Driving Game");

        CarGame game = new CarGame();

        frame.add(game);

        frame.pack();

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.setLocationRelativeTo(null);

        frame.setResizable(false);

        frame.setVisible(true);

        game.requestFocusInWindow();
    }
}
