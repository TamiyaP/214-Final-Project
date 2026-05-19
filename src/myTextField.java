import javax.swing.*;
import java.awt.*;


public class myTextField extends JTextField {
    public myTextField( int y) {

        this.setBounds((800-300)/2,y,300,25);

        this.setBorder(BorderFactory.createLineBorder(Color.darkGray));

    }
}