import javax.swing.*;
import java.awt.*;

public class myLabel extends JLabel{

    myLabel(String s){

        this.setBounds((800-500)/2,20,500,100);
        this.setHorizontalAlignment(JLabel.CENTER);
        this.setFont(new Font("Arial", Font.BOLD, 32));
        this.setText(s);

    }
}
