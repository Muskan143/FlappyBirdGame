package game;
import javax.swing.JFrame;

public class FlappyBird {

    public static void main(String[] args) {

        JFrame frame = new JFrame("Flappy Bird");

        // Create the game panel
        GamePanel panel = new GamePanel();

        // Add the panel to the frame
        frame.add(panel);

        frame.setSize(400, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        // Give keyboard focus to the panel
        panel.requestFocusInWindow();
    }
}
  

 