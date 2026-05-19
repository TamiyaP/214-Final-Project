import java.util.ArrayList;

public class dynamicArray implements PatientDatabase {

    private Patient[] data;
    private int size;
    private int capacity;

    private Patient[] deleted;
    private int delSize;


    public dynamicArray() {
        capacity = 1000;
        data = new Patient[capacity];
        size = 0;


        deleted = new Patient[200];
        delSize = 0;

    }


    public void updateRecord(Patient p) {
        for (int i = 0; i < size; i++) {

            if (data[i].getRecordId() == p.getRecordId()) {
                data[i] = p;

                return;
            }
        }
    }

    private void resize(){

        capacity *= 2;
        Patient[] newData = new Patient[capacity];

        for(int i = 0; i < size; i++){
            newData[i] = data[i];
        }

        data = newData;
    }


    private int findInsertPos(int id){
        int i = 0;
        while (i< size&& data[i].getRecordId()<id){
            i++;
        }
        return i;
    }

    public void insertRecord(Patient p) {
        if  (size == capacity) {
            resize();
        }

        int pos = findInsertPos(p.getRecordId());

        //shift
        for(int i = size; i >pos;i--){
            data[i] = data[i-1];
        }

        data[size] = p;
        size++;

    }


    //binary search
    public Patient searchRecord(int id) {

        int left = 0;
        int right = size - 1;

        while(left <= right){
            int mid = (left + right) / 2;

            if (data[mid].getRecordId() == id)
                return data[mid];

            if (data[mid].getRecordId() < id){
                left = mid + 1;

            }else{
                right = mid - 1;
            }
        }
        System.out.println("Record not found");
        return null;

    }



    public void addDeleted(Patient p) {
        if (delSize <200){
            deleted[delSize++]=p;


        }else{
            // remove oldest record
            Patient remove = deleted[0];

            //move everything left(forward)
            for(int i=1; i< 200;i++){
                deleted[i-1]= deleted[i];

            }

            deleted[199] = p;

            idManager.returnID(remove.getRecordId());
        }


    }

    public void deleteRecord(int id) {

        int index = searchRecordIndex(id);
        if (index == -1){
            System.out.println("Record not found");
            return;
        }

        //shift
        for (int i = index; i < size-1; i++){
            data[i] = data[i+1];
        }

        data[size - 1] = null;
        size--;
    }

    private int searchRecordIndex(int id) {
        for (int i = 0; i < size; i++) {
            if (data[i].getRecordId() == id) {
                return i;
            }
        }
        return -1;
    }



    //list prints from oldest to newest
    public void traverseRecords(){

        for (int i = 0; i < size; i++){
            System.out.print(data[i]);
        }
    }

    //list prints from newest to oldest
    public void traverseDeletedRecords(){

        for(int i = delSize -1; i >= 0; i--){
            System.out.print(deleted[i]);
        }
    }




}







