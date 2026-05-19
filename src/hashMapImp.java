import java.util.HashMap;

public class hashMapImp  implements PatientDatabase{

    private HashMap<Integer, Patient> map;


    public void updateRecord(Patient p){
        map.put(p.getRecordId(), p);
    }

    //recently deleted
    private Patient[] deleted;
    private int delsize;

    public hashMapImp(){
        map= new HashMap<>();

        deleted= new Patient[200];
        delsize=0;
    }

    //Insert
    public void insertRecord(Patient p){
        map.put(p.getRecordId(), p);

    }

    //search
    public Patient searchRecord(int id){
        return map.get(id);

    }

    //add to recently deleted
    private void addDeletedRecord(Patient p){
        if(delsize< 200){

            deleted[delsize++]=p;

        }else{
            Patient removed = deleted[0];

            //move forward
            for (int i=1; i<200; i++){
                deleted[i-1]=deleted[i];

            }

            deleted[199] =p;

            idManager.returnID(removed.getRecordId());
        }


    }

    //delete
    public void deleteRecord(int id){
        Patient removed = map.remove(id);

        if(removed!=null){
            addDeletedRecord(removed);
        }
    }


    public void traverseRecords(){
        for (Patient p : map.values()){
            System.out.println(p);
        }
    }

    public void traverseRecDeleted(){
        for (int i = delsize; i >= 0; i--){
            if (deleted[i]!=null){
                System.out.println(deleted[i]);

            }
        }
    }

}






