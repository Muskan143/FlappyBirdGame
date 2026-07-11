package game;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;

public class GamePanel extends JPanel implements ActionListener, KeyListener {

    Bird bird = new Bird();

    Timer timer;

    ArrayList<Pipe> pipes = new ArrayList<>();

    Random random = new Random();

    boolean gameOver = false;

    public GamePanel() {

        setBackground(Color.CYAN);

        setFocusable(true);

        addKeyListener(this);

        pipes.add(new Pipe(400, random.nextInt(200) + 100));
        pipes.add(new Pipe(650, random.nextInt(200) + 100));

        timer = new Timer(20, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        // Draw Bird
        bird.draw(g);

        // Draw Pipes
        for (Pipe pipe : pipes) {
            pipe.draw(g);
        }

        // Game Over Message
        if (gameOver) {
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 30));
            g.drawString("GAME OVER", 90, 250);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (gameOver) {
            return;
        }

        // Gravity
        bird.velocity++;

        // Move Bird
        bird.y += bird.velocity;

        // Bird touches the ground
        if (bird.y >= 540) {
            bird.y = 540;
            gameOver = true;
            timer.stop();
        }

        // Bird goes above the screen
        if (bird.y <= 0) {
            bird.y = 0;
        }

        // Move Pipes
        for (Pipe pipe : pipes) {

            pipe.x -= 5;

            if (pipe.x < -60) {
                pipe.x = 400;
                pipe.topHeight = random.nextInt(200) + 100;
            }

            // Check Collision
            if (bird.getBounds().intersects(pipe.getTopPipe()) ||
                bird.getBounds().intersects(pipe.getBottomPipe())) {

                gameOver = true;
                timer.stop();
            }
        }

        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {

        if (!gameOver && e.getKeyCode() == KeyEvent.VK_SPACE) {
            bird.velocity = -12;
        }

    }

    @Override
    public void keyReleased(KeyEvent e) {

    }

    @Override
    public void keyTyped(KeyEvent e) {

    }
}