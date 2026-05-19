import javax.swing.*;
import java.awt.*;

public class smLabel extends JLabel {
    smLabel(String text,int y){

        super(text);
        this.setBounds((800-400)/2,y,400,100);
        this.setHorizontalAlignment(JLabel.CENTER);
        this.setFont(new Font("Calibri", Font.BOLD, 16));

    }

}
