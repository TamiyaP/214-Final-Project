import javax.swing.*;
import java.awt.*;

public class myButton extends JButton {
    myButton(String named, int x,int y){

        this.setFont(new Font("Arial",Font.BOLD,16));
        this.setFocusPainted(false);
        this.setBorderPainted(true);

        this.setText(named);
        this.setBounds(x,y,100,40);
        this.setHorizontalAlignment(JLabel.CENTER);

        this.setLayout(null);
    }
}

