import java.util.ArrayList;
import java.util.Collections;

public class Task1_bubblesort_optimised {

    //TODO(VI må forklare godt hva Collection.Swap er og hvorfor vi bruker det heller enn å lage vår egen swap func)

    static void main() {
        ArrayList<Wine> originalWines = DataLoader.readFiles();
        Timer timer1 = new Timer();
        Timer timer2 = new Timer();

        ArrayList<Wine> wines1 = new ArrayList<>(originalWines);
        timer1.startTimer();
        bubbleSort(wines1);
        timer1.stopTimer();
        IO.println("Time taken to sort array: " + timer1.timeElapsedMicros() + " micro seconds.");

        ArrayList<Wine> wines2 = new ArrayList<>(originalWines);
        Collections.shuffle(wines2);
        timer2.startTimer();
        bubbleSort(wines2);
        timer2.stopTimer();
        IO.println("Time taken to sort array (randomly shuffle): " + timer2.timeElapsedMicros() + " micro seconds.");
    }

    /*
     * SOURCECODE BUBBLE SORT
     * Title: Java Program for Bubble Sort
     * Author: kartik (Manager: geeksforgeeks)
     * Source: https://www.geeksforgeeks.org/dsa/java-program-for-bubble-sort/
     * Date: 2025
     * Publisher name: geeksforgeeks
     *
     * Code has been rewritten to work with ArrayList of wines alcohol content from both reds and whites
     */

    public static int[] bubbleSort(ArrayList<Wine> wines) {

        int count = 0;
        int swap = 0;
        int n = wines.size();

        for (int i = 0; i < n - 1; i++) {
            count++;

            boolean swapped = false;

            for (int j = 0; j < n - i - 1; j++){
                if (wines.get(j).alcohol() > wines.get(j + 1).alcohol()) {
                    Wine temp = wines.get(j);
                    wines.set(j, wines.get(j + 1));
                    wines.set(j + 1, temp);
                    swap++;
                    swapped = true;
                }
            }

            if (!swapped) break;
        }
        // Returns that can be later used for benchmarks and analytics
        return new int[]{count, swap};
    }

}
