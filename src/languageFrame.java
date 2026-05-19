public class languageFrame extends myFrame{

    private myButton dynaButton, linkedButton, hashbutton, queueButton;

    languageFrame() {

        this.dynaButton = new myButton("Dynamic Array", (800 - 250) / 2, 150);
        dynaButton.setBounds((800-250)/2, 150, 250, 40);
        add(dynaButton);

        this.linkedButton = new myButton("Linked List", (800 - 250) / 2, 225);
        linkedButton.setBounds((800 - 250) / 2, 225, 250, 40);
        add(linkedButton);

        this.hashbutton = new myButton("Hash Map", (800 - 250) / 2, 300);
        hashbutton.setBounds((800 - 250) / 2, 300, 250, 40);
        add(hashbutton);

        this.queueButton = new myButton("Queue/Priority Queue", (800 - 250) / 2, 375);
        queueButton.setBounds((800 - 250) / 2, 375, 250, 40);
        add(queueButton);


        dynaButton.addActionListener(e -> {
            Main.database = new dynamicArray();

            new homeFrame().setVisible(true);
            languageFrame.this.setVisible(false);
        });

        linkedButton.addActionListener(e -> {
            Main.database = new linkedList();
            new homeFrame().setVisible(true);
            languageFrame.this.setVisible(false);
        });

        hashbutton.addActionListener(e -> {
            Main.database = new hashMapImp();
            new homeFrame().setVisible(true);
            languageFrame.this.setVisible(false);
        });

        queueButton.addActionListener(e -> {
            Main.database = new queueCombo();
            new homeFrame().setVisible(true);
            languageFrame.this.setVisible(false);
        });

    }
}
