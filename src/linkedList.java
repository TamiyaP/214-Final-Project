
public class linkedList implements PatientDatabase{

    private NodeType head;
    private int size;

    private Patient[] deleted;
    private int deletedSize;


    public linkedList() {
        head = null;
        size = 0;

        deleted = new Patient[200];
        deletedSize = 0;
    }


    public void insertRecord(Patient p){

        NodeType newNode = new NodeType(p);

        if(head == null){
            head = newNode;
            size++;
            return;
        }

        NodeType current = head;
        while(current.next != null){
            current = current.next;

        }

        current.next = newNode;
        size++;
    }

    public Patient searchRecord(int id){

        NodeType current = head;

        while(current != null){
            if(current.data.getRecordId() == id){
                return current.data;
            }
            current = current.next;
        }
        return null;
    }

    private void addDeletedRec(Patient p){
        if (deletedSize <200){
            deleted[deletedSize++] = p;
        }else{
            Patient removed = deleted[0];
            for(int i = 1; i <200; i++){
                deleted[i-1] = deleted[i];

            }
            deleted[199] = p;

            idManager.returnID(removed.getRecordId());
        }

    }

    public void deleteRecord(int id){

        if(head == null){return;}

        //delete head
        if (head.data.getRecordId() == id){
            head = head.next;
            size--;
            return;
        }

        NodeType current = head;

        while(current.next != null){
            if(current.next.data.getRecordId() == id){
                addDeletedRec(current.next.data);

                current.next = current.next.next;
                size--;
                return;

            }

            current =  current.next;
        }
    }


    public void traverseRecords(){

        NodeType current = head;
        while(current != null){
            System.out.print(current.data);
            current = current.next;
        }

    }

    public void traverseDeletedRecs(){
        System.out.print("Recently deleted records: ");

        for(int i = deletedSize-1; i>= 0 ; i--){
            System.out.println(deleted[i]);
        }
    }


    public int getSize(){
        return size;
    }

    public void updateRecord(Patient p){
        NodeType current = head;

        while(current.next != null){
            if(current.data.getRecordId() == p.getRecordId()){

                current.data = p;
                return;
            }

            current = current.next;
        }
    }

}
