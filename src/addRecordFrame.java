import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class addRecordFrame extends myFrame {

    private myLabel recordLabel;
    private smLabel idLabel, nameLabel, ageLabel, genderLabel, bloodTypeLabel, conditionLabel;
    private smLabel hospitalLabel, admissionTypeLabel, billLabel, insuranceLabel;
    private myTextField nameField, ageField, genderField, bloodTypeField, conditionField;
    private myTextField hospitalField, admissionTypeField, billField, insuranceField;
    private myButton saveButton, cancelButton;

    public addRecordFrame() {

        setTitle("New Record");

        this.recordLabel = new myLabel("New Patient Record");
        recordLabel.setBounds((800-500)/2, 5,500,60);
        add(this.recordLabel);

        this.idLabel = new smLabel("Record ID: ", 30);
        add(this.idLabel);


        this.nameLabel = new smLabel("Patient Name", 60);
        add(this.nameLabel);

        this.nameField = new myTextField(120);
        add(this.nameField);



        this.ageLabel = new smLabel("Age", 180);
        ageLabel.setBounds(70, 160, 300, 25);
        add(this.ageLabel);

        this.ageField = new myTextField(210);
        ageField.setBounds(70, 190, 300, 25);
        add(this.ageField);


        this.genderLabel = new smLabel("Gender", 255);
        genderLabel.setBounds(70, 235, 300, 25);
        add(this.genderLabel);

        this.genderField = new myTextField(285);
        genderField.setBounds(70, 265, 300, 25);
        add(this.genderField);


        this.bloodTypeLabel = new smLabel("Blood Type", 330);
        bloodTypeLabel.setBounds(70, 310, 300, 25);
        add(this.bloodTypeLabel);

        this.bloodTypeField = new myTextField(360);
        bloodTypeField.setBounds(70, 340, 300, 25);
        add(this.bloodTypeField);


        this.conditionLabel = new smLabel("Medical Condition", 180);
        conditionLabel.setBounds(430, 160, 300, 25);
        add(this.conditionLabel);

        this.conditionField = new myTextField(210);
        conditionField.setBounds(430, 190, 300, 25);
        add(this.conditionField);


        this.insuranceLabel = new smLabel("Insurance Provider", 255);
        insuranceLabel.setBounds(430, 235, 300, 25);
        add(this.insuranceLabel);

        this.insuranceField = new myTextField(285);
        insuranceField.setBounds(430, 265, 300, 25);
        add(this.insuranceField);


        this.hospitalLabel = new smLabel("Hospital", 330);
        hospitalLabel.setBounds(430, 310, 300, 25);
        add(this.hospitalLabel);

        this.hospitalField = new myTextField(360);
        hospitalField.setBounds(430, 340, 300, 25);
        add(this.hospitalField);




        this.admissionTypeLabel = new smLabel("Admission Type", 345);
        add(this.admissionTypeLabel);

        this.admissionTypeField = new myTextField(410);
        add(this.admissionTypeField);



        this.billLabel = new smLabel("Bill Amount", 410);
        add(this.billLabel);

        this.billField = new myTextField(470);
        add(this.billField);


        this.saveButton = new myButton("Save", 650, 515);
        add(saveButton);

        this.cancelButton = new myButton("Cancel",50, 515);
        add(cancelButton);



        cancelButton.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){
                addRecordFrame.this.setVisible(false);
                new homeFrame().setVisible(true);
            }
        });

        saveButton.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent e){

                try {
                    String name = nameField.getText();
                    int age = Integer.parseInt(ageField.getText());
                    String gender = genderField.getText();
                    String bloodType = bloodTypeField.getText();
                    String condition = conditionField.getText();
                    String insurance = insuranceField.getText();
                    String hospital = hospitalField.getText();
                    String admissionType = admissionTypeField.getText();
                    double bill = Double.parseDouble(billField.getText());

                    int recordId = idManager.getNextID();


                    Patient patient = new Patient(recordId, name, age, gender, bloodType, condition, hospital, insurance,
                            bill, admissionType);

                    Main.database.insertRecord(patient);
                    addRecordFrame.this.setVisible(false);
                    new recordFrame(patient).setVisible(true);

                }catch (NumberFormatException n){
                    JOptionPane.showMessageDialog(null, "Please enter valid age and bill.");

                }
            }
        });

    }
}
