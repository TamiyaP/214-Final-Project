import java.util.Arrays;

public class Testing {

    public static void main(String[] args) {

        int[] dataSize = {1000, 5000, 10000};

        for (int size : dataSize) {
            System.out.println("Data size: " + size);

            Patient[] data = DataManager.loadPatients("data/healthcare_data.csv", size);
            int[] ids = extractIds(data);

            testDynaArray(data, ids);
            testLinkedLst(data, ids);
            testHashMap(data, ids);
            testQueues(data, ids);

        }
    }

    public static int[] extractIds(Patient[] data) {
        int count = 0;

        for( Patient patient : data) {
            if (patient != null) {
                count++;
            }
        }
        int[] ids = new int[count];
        int index = 0;
        for( Patient patient : data) {
            if (patient != null) {
                ids[index++] = patient.getRecordId();

            }
        }

        return ids;

    }

    //timer
    public static long time(Runnable test){

        long start = System.nanoTime();
        test.run();
        long end = System.nanoTime();
        return end - start;
    }



    public static void testDynaArray(Patient[] data, int[] ids){
        dynamicArray arr = new dynamicArray();

        long insert = time(() -> {
            for (Patient p :data ) arr.insertRecord(p);
        });

        long search = time(() -> {
            for (int id : ids) arr.searchRecord(id);
        });


        long delete = time(() -> {
            for (int id : ids) arr.deleteRecord(id);
        });

        long traverse = time(arr::traverseRecords);

        printResults("Dynamic Array", insert, search, delete, traverse);

    }

    public static void testLinkedLst(Patient[] data, int[] ids) {

        linkedList list = new linkedList();

        long insert = time(() -> {
            for (Patient p : data) list.insertRecord(p);
        });

        long search = time(() -> {
            for (int id : ids) list.searchRecord(id);
        });

        long delete = time(() -> {
            for (int id : ids) list.deleteRecord(id);
        });

        long traverse = time(list::traverseRecords);

        printResults("Linked List", insert, search, delete, traverse);
    }

    public static void testHashMap(Patient[] data, int[] ids) {

        hashMapImp map = new hashMapImp();

        long insert = time(() -> {
            for (Patient p : data) map.insertRecord(p);
        });

        long search = time(() -> {
            for (int id : ids) map.searchRecord(id);
        });

        long delete = time(() -> {
            for (int id : ids) map.deleteRecord(id);
        });

        long traverse = time(map::traverseRecords);

        printResults("HashMap", insert, search, delete, traverse);
    }




    public static void testQueues(Patient[] data, int[] ids) {

        queueCombo q = new queueCombo();


        long insert = time(() -> {

            for (Patient p : data) q.insertRecord(p);
        });


        long search = time(()->{
            for (int id : ids) q.searchRecord(id);
        });


        long delete = time(()-> {

            for (int id : ids) {
                q.deleteRecord(id);
            }

        });


        long traverse = time(q::traverseRecords);

        printResults("Queue/Priority Queue", insert, search, delete, traverse);
    }

    public static void printResults(String name, long insert, long search, long delete, long traverse) {


        System.out.println( name);

        System.out.println("Insert:   " + insert / 1_000_000.0 + " ms");

        System.out.println("Search:   " + search / 1_000_000.0 + " ms");
        System.out.println("Delete:   " + delete / 1_000_000.0 + " ms");

        System.out.println("Traverse: " + traverse / 1_000_000.0 + " ms");
    }
}
