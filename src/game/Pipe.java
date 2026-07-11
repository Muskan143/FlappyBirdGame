package game;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;

public class Pipe {

    int x;
    int topHeight;

    int width = 60;
    int gap = 150;

    public Pipe(int x, int topHeight) {
        this.x = x;
        this.topHeight = topHeight;
    }

    public void draw(Graphics g) {

        g.setColor(Color.GREEN);

        // Top Pipe
        g.fillRect(x, 0, width, topHeight);

        // Bottom Pipe
        g.fillRect(x, topHeight + gap, width, 600);

    }

    public Rectangle getTopPipe() {
        return new Rectangle(x, 0, width, topHeight);
    }

    public Rectangle getBottomPipe() {
        return new Rectangle(x, topHeight + gap, width, 600);
    }
}