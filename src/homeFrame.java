import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class homeFrame extends myFrame {

    private myLabel homeLabel;
    private myButton searchButton, addButton, allButton, recDelButton, logoutButton;
    private myTextField searchTextField;
    private smLabel smHomeLabel;

    public homeFrame() {
        this.setTitle("Home");

        this.homeLabel = new myLabel("Welcome to Patient Records!");
        add(homeLabel);

        this.smHomeLabel = new smLabel("Insert record ID to search", 125);
        add(smHomeLabel);

        this.searchTextField = new myTextField(200);
        add(searchTextField);

        this.searchButton = new myButton("Search",(800-100)/2, 250);
        add(searchButton);

        this.addButton = new myButton("Add Record",(800-100)/2, 350);
        addButton.setBounds((800-125)/2, 350, 125, 40);
        add(addButton);

        this.allButton = new myButton("View All",(800-100)/2, 400);
        add(allButton);

        this.recDelButton = new myButton("Recently Deleted",(800-250)/2, 450);
        recDelButton.setBounds((800-250)/2, 450, 250, 40);
        add(recDelButton);

        this .logoutButton = new myButton("Logout",(800-100)/2, 500);
        add(logoutButton);



        searchButton.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                homeFrame.this.setVisible(false);
            }
        });


        addButton.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                homeFrame.this.setVisible(false);
                new addRecordFrame().setVisible(true);
            }
        });

        allButton.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                homeFrame.this.setVisible(false);
                new viewAllFrame().setVisible(true);
            }
        });

        recDelButton.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                homeFrame.this.setVisible(false);
                new recentlyDeletedFrame().setVisible(true);
            }
        });

        logoutButton.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                homeFrame.this.setVisible(false);
                new loginFrame().setVisible(true);
            }
        });
    }


}
