import java.io.*;
import java.util.*;

public class DataManager {
    public static Patient[] loadPatients(String filePath, int capacity) {

        Patient[] data = new Patient[capacity];
        int idx = 0;

        try {
            InputStream is = DataManager.class.getClassLoader().getResourceAsStream("data/healthcare_data.csv");


            if (is == null) {
                throw new FileNotFoundException("File not found: " + filePath);
            }

            BufferedReader br = new BufferedReader(new InputStreamReader(is));
            String line;
            br.readLine();


            while ((line = br.readLine()) != null && idx < capacity) {

                if (line.trim().isEmpty()) continue;

                try {
                    String[] parts = line.split(",");

                    if(parts.length <9 ){
                        continue;
                    }

                    int id = idManager.getNextID();

                    String name = dataFixer.fixName(parts[0].trim());

                    int age = Integer.parseInt(parts[1].trim());

                    String gender = parts[2].trim();
                    String bloodType = parts[3].trim();
                    String condition = parts[4].trim();
                    String hospital = parts[5].trim();

                    String insurance = parts[6].trim();


                    double bill = Double.parseDouble(parts[7].trim());



                    String admissionType = parts[8].trim();

                    data[idx++] = new Patient(id, name, age, gender, bloodType, condition, hospital, insurance,bill, admissionType

                );



            }catch (Exception e){
                continue;
                }
            }


            br.close();

        } catch (Exception e) {

            System.err.println("Error reading row: ");
            System.out.println();
            e.printStackTrace();
        }
        return data;


    }
}
