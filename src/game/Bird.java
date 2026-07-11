package game;


import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;

public class Bird {

    int x = 100;
    int y = 250;

    int width = 30;
    int height = 30;

    int velocity = 0;

    // Draw the bird
    public void draw(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillOval(x, y, width, height);
    }

    // Collision box
    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }
}