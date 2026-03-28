import org.apache.commons.lang3.ObjectUtils;

import java.util.ArrayList;
import java.util.Random;

public class Task2_insertionsort {
    static void main() {

        ArrayList<Wine> wines = DataLoader.readFiles();
        Timer timer = new Timer();

        timer.startTimer();
        insertionSort(wines);
        timer.stopTimer();

        IO.println("Time taken to sort array: " + timer.timeElapsedMicros() + " micro seconds.");
    }

    public static int[] insertionSort(ArrayList<Wine> wines){


        return null;
    }

}
