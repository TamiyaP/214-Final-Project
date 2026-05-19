import java.util.PriorityQueue;
import java.util.Comparator;

public class queueCombo implements PatientDatabase{

    private NodeType front;
    private NodeType rear;
    private int size;

    private PriorityQueue<Patient> pq;

    private Patient[] deleted;
    private int deletedSize;

    public queueCombo(){
        front = null;
        rear = null;
        size = 0;

        deleted = new Patient[200];
        deletedSize = 0;

        pq = new PriorityQueue<>(new Comparator<Patient>() {

            public int compare(Patient p1, Patient p2) {

                int pri1 = getPriority(p1.getAdmissionType());
                int pri2 = getPriority(p2.getAdmissionType());

                if (pri1 != pri2) {
                    return pri1 - pri2;
                }

                return p1.getRecordId() - p2.getRecordId();

            }

            private int getPriority(String type){

                switch(type.toLowerCase()) {
                    case "emergency": return 1;
                    case "urgent": return 2;
                    case "elective": return 3;
                    default: return 4;
                }
            }


        });
    }


    //enqueue
    public void insertRecord(Patient p){

        NodeType newNode = new NodeType(p);

        if(rear==null){
            front = rear = newNode;
        }else{
            rear.next = newNode;
            rear = newNode;
        }
        size++;

        pq.add(p);
    }

    //recently deleted
    private void addDeleted(Patient p){
        if (deletedSize < 200){
            deleted[deletedSize++] =p;

        }else{
            Patient removed = deleted[0];
            for(int i =1; i <200; i++){
                deleted[i-1] = deleted[i];


            }
            deleted[199] = p;

            idManager.returnID(removed.getRecordId());
        }
    }

    public void deleteRecord(int id) {
        boolean deleted = false;

        //queue delete
        if (front != null) {
            if (front.data.getRecordId() == id) {
                addDeleted(front.data);
                front = front.next;

                if (front == null) {
                    rear = null;
                }

                size--;
                return;

            } else {
                NodeType current = front;

                while (current.next != null) {
                    if (current.next.data.getRecordId() == id) {

                        addDeleted(current.next.data);
                        current.next = current.next.next;

                        if (current.next == null) {
                            rear = current;
                        }

                        size--;
                        deleted = true;
                        break;
                    }
                    current = current.next;

                }
            }
        }
        // priority queue remove

        if (deleted) {
            pq.removeIf(p -> p.getRecordId() == id);
        }

        return;
    }

    public Patient searchRecord(int id) {

        NodeType current = front;
        while (current != null) {
            if (current.data.getRecordId() == id) {

                return current.data;
            }
            current = current.next;
        }

        return null;
    }
    //FIFO traversal
    public void traverseRecords(){
        NodeType current = front;
        System.out.println("FIFO Processing Order: ");

        while (current != null){
            System.out.println(current.data);
            current = current.next;

        }
    }


    //Priority queue traversal
    public void traversePriRecords() {

        System.out.println("Priority Processing Order: ");
        PriorityQueue<Patient> temp = new PriorityQueue<>(pq);

        while (!temp.isEmpty()){
            System.out.println(temp.poll());
        }
    }

    public void traverseDeleted() {

        for (int i = deletedSize- 1; i >= 0; i--) {

            System.out.println(deleted[i]);
        }
    }

    public void updateRecord(Patient p){
        NodeType current = front;
        while (current != null) {

            if (current.data.getRecordId() == p.getRecordId()) {
                current.data = p;
                pq.removeIf(patient -> patient.getRecordId() == p.getRecordId());

            }
            pq.add(p);
            return;
        }
        current = current.next;

    }
}
