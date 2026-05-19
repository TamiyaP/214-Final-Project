import javax.swing.*;
import java.awt.*;

public class myFrame extends JFrame {
    myFrame() {
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(800, 600);
        this.setResizable(false);
        this.getContentPane().setBackground(new Color(170, 222, 231));
        this.setLayout(null);
    }
}
