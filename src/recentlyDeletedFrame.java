public class recentlyDeletedFrame extends myFrame {

    private myLabel recentlyDeletedLabel;
    private myButton backButton;

    public recentlyDeletedFrame() {
        this.setTitle("Recently Deleted ");

        this.recentlyDeletedLabel = new myLabel("Recently Deleted ");
        add(recentlyDeletedLabel);


        this.backButton = new myButton("Back",50, 515);
        add(backButton);


    }
}
