import javax.swing.*;
import java.awt.*;

public class myNoEditTextField extends JTextField {

    myNoEditTextField(int y) {


        this.setBounds((800-300)/2,y,300,25);
        this.setBorder(BorderFactory.createLineBorder(Color.black));
        this.setBackground(null);
        this.setEditable(false);
        this.setFocusable(false);
        this.setHorizontalAlignment(JTextField.CENTER);
        this.setFont(new Font("Arial", Font.PLAIN, 16));



    }
}

