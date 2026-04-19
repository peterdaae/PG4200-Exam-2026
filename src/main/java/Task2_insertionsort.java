import java.util.ArrayList;
import java.util.Collections;

public class Task2_insertionsort {


    static void main() {
        ArrayList<Wine> originalWines = DataLoader.readFiles();
        Timer timer1 = new Timer();
        Timer timer2 = new Timer();

        // Unshuffled wines
        ArrayList<Wine> wines1 = new ArrayList<>(originalWines);
        timer1.startTimer();
        insertionSort(wines1);
        timer1.stopTimer();
        IO.println("Time taken to sort array: " + timer1.timeElapsedMicros() + " micro seconds.");

        // Randomly Shuffled wines
        ArrayList<Wine> wines2 = new ArrayList<>(originalWines);
        Collections.shuffle(wines2);
        timer2.startTimer();
        insertionSort(wines2);
        timer2.stopTimer();
        IO.println("Time taken to sort array (randomly shuffle): " + timer2.timeElapsedMicros() + " micro seconds.");
    }

    /*
    * SOURCECODE INSERTION SORT
    * Title: Insertion Sort in Java
    * Author: baeldung
    * Source: https://www.baeldung.com/java-insertion-sort
    * Date: 2026
    * Publisher name: Baeldung
    *
    * Code has been rewritten to work with ArrayList of wines alcohol content from both reds and whites
    */

    //List is split into sorted and unsorted, takes each wine from unsorted part and inserts into correct pos in sorted part
    public static void insertionSort(ArrayList<Wine> wines) {
        int i, j;
        for (i = 1; i < wines.size(); i++) {
            Wine currentWine = wines.get(i);
            j = i;
            while (j > 0 && wines.get(j - 1).alcohol() > currentWine.alcohol()) {
                wines.set(j, wines.get(j - 1));
                j--;
            }
            wines.set(j, currentWine);
        }
    }
}
