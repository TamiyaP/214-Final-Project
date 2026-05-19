import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Main{

    public static PatientDatabase database;

    public static void main(String[] args){


        JButton login = new JButton("Login");
        JButton register = new JButton("Register");
        register.setBounds(200,200,100,50);
        JButton text = new JButton("Text");

        register.setVisible(true);


        login.setBounds(100,100,100,30);
        login.setBackground(Color.GRAY);
        login.setSize(100,30);


        JTextField name = new JTextField();
        name.setBounds(400,100,100,30);
        name.setBackground(Color.GRAY);
        name.setSize(100,30);
        name.setVisible(true);

        register.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                if (e.getSource() == register){
                    System.out.println("Hello, " + name.getText());
                }
            }
        });

        homeFrame homeFrame = new homeFrame();

        login.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                homeFrame.setVisible(false);
            }
        });






        loginFrame loginFrame = new loginFrame();

        Main.database = new dynamicArray();

        homeFrame.setVisible(false);
        loginFrame.setVisible(true);

        languageFrame languageFrame = new languageFrame();
        languageFrame.setVisible(true);

        addRecordFrame addRecordFrame = new addRecordFrame();
        addRecordFrame.setVisible(false);

        deletedRecordFrame deletedRecordFrame = new deletedRecordFrame();
        deletedRecordFrame.setVisible(false);

        recentlyDeletedFrame recentlyDeletedFrame = new recentlyDeletedFrame();
        recentlyDeletedFrame.setVisible(false);

    }
}
