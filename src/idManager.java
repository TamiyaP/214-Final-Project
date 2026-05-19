import java.util.HashSet;
import java.util.Random;

public class idManager {

    private static final int minID = 10000;
    private static final int maxID = 99999;

    private static boolean[] used = new boolean[maxID + 1];
    private static int nextID = minID;

    public static int getNextID() {

        for (int i = nextID; i <= maxID; i++){
            if (!used[i]){
                used[i] = true;
                nextID = i+1;
                return i;
            }
        }

        for(int i = minID; i <nextID; i++){
            if (!used[i]){
                used[i] = true;
                nextID = i+1;
                return i;
            }
        }

        throw new RuntimeException("No available IDs");
    }

    //return id
    public static void returnID(int id) {

        if (id >= minID && id <= maxID) {
            used[id] = false;
        }
    }


    //reset for testing
    public static void reset(){

        for (int i= minID; i <= maxID; i++){
            used[i] = false;
        }
        nextID = minID;
    }

}
