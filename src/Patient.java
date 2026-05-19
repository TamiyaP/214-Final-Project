
public class Patient {

        String name, gender, insurance, bloodType, condition, hospital, admissionType;
        int age, recordId;
        double bill;


        public Patient(int recordId, String name, int age, String gender, String bloodType, String condition, String hospital, String
                        insurance, double bill, String admissionType) {
                this.name = name;

                this.gender = gender;

                this.insurance = insurance;
                this.bloodType = bloodType;
                this.condition = condition;
                this.hospital = hospital;
                this.admissionType = admissionType;
                this.age = age;
                this.recordId= recordId;
                this.bill = bill;

        }

        public String getName() {return name;}
        public String getGender() {return gender;}
        public String getInsurance() {return insurance;}
        public String getBloodtype() {return bloodType;}
        public String getCondition() {return condition;}
        public String getHospital() {return hospital;}
        public String getAdmissionType() {return admissionType;}
        public int getAge() {return age;}
        public int getRecordId() {return recordId;}
        public double getBill() {return bill;}


        public String toString() {
                return "ID: "+recordId+
                        "\nName: "+name+
                        "\nAge: "+age+
                        "\nGender: "+gender+
                        "\nBlood Type: "+bloodType+
                        "\nCondition: "+condition+
                        "\nAdmission Type: "+admissionType+
                        "\nHospital: " + hospital +
                        "\nInsurance: " + insurance +
                        "\nBill: $" + bill;
        }
}
