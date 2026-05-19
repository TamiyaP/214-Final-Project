public interface PatientDatabase {

    void insertRecord(Patient p);
    Patient searchRecord(int id);
    void updateRecord(Patient p);
    void deleteRecord(int id);
}
