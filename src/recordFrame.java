import javax.swing.*;

public class recordFrame extends myFrame {

    private Patient patient;
    private PatientDatabase database;
    private myLabel recordLabel;
    private smLabel idLabel, nameLabel, ageLabel, genderLabel, bloodTypeLabel, conditionLabel;
    private smLabel hospitalLabel, admissionTypeLabel, billLabel, insuranceLabel;
    private myNoEditTextField nameField, ageField, genderField, bloodTypeField, conditionField;
    private myNoEditTextField hospitalField, admissionTypeField, billField, insuranceField;
    private myButton editButton, backButton, deleteButton;

    public recordFrame(Patient patient) {

        setTitle("Record");

        this.recordLabel = new myLabel("Patient Record");
        recordLabel.setBounds((800-500)/2, 5,500,60);
        add(this.recordLabel);

        this.idLabel = new smLabel("Record ID: ", 30);
        add(this.idLabel);


        this.nameLabel = new smLabel("Patient Name", 60);
        add(this.nameLabel);

        this.nameField = new myNoEditTextField(120);
        add(this.nameField);



        this.ageLabel = new smLabel("Age", 180);
        ageLabel.setBounds(70, 160, 300, 25);
        add(this.ageLabel);

        this.ageField = new myNoEditTextField(210);
        ageField.setBounds(70, 190, 300, 25);
        add(this.ageField);


        this.genderLabel = new smLabel("Gender", 255);
        genderLabel.setBounds(70, 235, 300, 25);
        add(this.genderLabel);

        this.genderField = new myNoEditTextField(285);
        genderField.setBounds(70, 265, 300, 25);
        add(this.genderField);


        this.bloodTypeLabel = new smLabel("Blood Type", 330);
        bloodTypeLabel.setBounds(70, 310, 300, 25);
        add(this.bloodTypeLabel);

        this.bloodTypeField = new myNoEditTextField(360);
        bloodTypeField.setBounds(70, 340, 300, 25);
        add(this.bloodTypeField);


        this.conditionLabel = new smLabel("Medical Condition", 180);
        conditionLabel.setBounds(430, 160, 300, 25);
        add(this.conditionLabel);

        this.conditionField = new myNoEditTextField(210);
        conditionField.setBounds(430, 190, 300, 25);
        add(this.conditionField);


        this.insuranceLabel = new smLabel("Insurance", 255);
        insuranceLabel.setBounds(430, 235, 300, 25);
        add(this.insuranceLabel);

        this.insuranceField = new myNoEditTextField(285);
        insuranceField.setBounds(430, 265, 300, 25);
        add(this.insuranceField);


        this.hospitalLabel = new smLabel("Hospital", 330);
        hospitalLabel.setBounds(430, 310, 300, 25);
        add(this.hospitalLabel);

        this.hospitalField = new myNoEditTextField(360);
        hospitalField.setBounds(430, 340, 300, 25);
        add(this.hospitalField);




        this.admissionTypeLabel = new smLabel("Admission Type", 345);
        add(this.admissionTypeLabel);

        this.admissionTypeField = new myNoEditTextField(410);
        add(this.admissionTypeField);



        this.billLabel = new smLabel("Bill Amount", 410);
        add(this.billLabel);

        this.billField = new myNoEditTextField(470);
        add(this.billField);


        this.editButton = new myButton("Edit", (800-100)/2, 515);
        add(editButton);

        this.backButton = new myButton("Back",50, 515);
        add(backButton);

        this.deleteButton = new myButton("Delete", 650, 515);
        add(deleteButton);

        idLabel.setText("Record ID: " + patient.getRecordId());

        nameField.setText(patient.getName());
        ageField.setText(String.valueOf(patient.getAge()));
        genderField.setText(patient.getGender());
        bloodTypeField.setText(patient.getBloodtype());
        conditionField.setText(patient.getCondition());
        insuranceField.setText(patient.getInsurance());
        hospitalField.setText(patient.getHospital());
        admissionTypeField.setText(patient.getAdmissionType());
        billField.setText(String.valueOf(patient.getBill()));


        deleteButton.addActionListener(e->{
            Main.database.deleteRecord(patient.getRecordId());
            recordFrame.this.setVisible(false);
            new homeFrame().setVisible(true);
        });

        backButton.addActionListener(e->{
            recordFrame.this.setVisible(false);
            new homeFrame().setVisible(true);
        });


    }
}

