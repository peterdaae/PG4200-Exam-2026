import java.util.ArrayList;
import java.util.Collections;

public class Task1_bubblesort_optimised {


    static void main() {
        ArrayList<Wine> originalWines = DataLoader.readFiles();
        Timer timer1 = new Timer();
        Timer timer2 = new Timer();

        ArrayList<Wine> wines1 = new ArrayList<>(originalWines);
        timer1.startTimer();
        int[] result1 = bubbleSort(wines1);
        timer1.stopTimer();
        IO.println("Time taken to sort array: " + timer1.timeElapsedMicros() + " micro seconds.");
        IO.println("Passes: " + result1[0]);
        IO.println("Swaps: " + result1[1]);

        IO.println();

        ArrayList<Wine> wines2 = new ArrayList<>(originalWines);
        Collections.shuffle(wines2);
        timer2.startTimer();
        int[] result2 = bubbleSort(wines2);
        timer2.stopTimer();
        IO.println("Time taken to sort array (randomly shuffle): " + timer2.timeElapsedMicros() + " micro seconds.");
        IO.println("Passes: " + result2[0]);
        IO.println("Swaps: " + result2[1]);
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

        for (int i = 0; i < n - 1; i++) {           //Controls number of passes
            count++;

            boolean swapped = false;

            for (int j = 0; j < n - i - 1; j++){    // Compares adjacent elements
                if (wines.get(j).alcohol() > wines.get(j + 1).alcohol()) { // If element in worng order (j bigger than j + 1)
                    Wine temp = wines.get(j);
                    wines.set(j, wines.get(j + 1));
                    wines.set(j + 1, temp);
                    swap++;
                    swapped = true;
                }
            }

            if (!swapped) break; // Stops early if no swaps happen
        }
        // Returns that can be later used for benchmarks and analytics
        return new int[]{count, swap};
    }

}
