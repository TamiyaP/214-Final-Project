import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class loginFrame extends myFrame {

    private myButton signinButton;
    private myLabel loginLabel;
    private myTextField username;
    private myTextField password;
    private smLabel usrLabel;
    private smLabel passLabel;



    public loginFrame(){

        this.setTitle("Login");


        this.loginLabel = new myLabel("Login");
        add(this.loginLabel);


        this.usrLabel = new smLabel("Username", 130);
        this.add(this.usrLabel);

        this.username = new myTextField(200);
        this.add(username);

        //password label
        this.passLabel = new smLabel("Password", 230);
        this.add(passLabel);

        //password text field
        this.password = new myTextField(300);
        this.add(password);


        this.signinButton = new myButton( "Sign in",(800-100)/2, 400);
        this.add(signinButton);


        signinButton.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                loginFrame.this.setVisible(false);
                new homeFrame().setVisible(true);
            }
        });


    }
}
