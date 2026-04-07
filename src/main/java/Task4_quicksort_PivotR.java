import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;

public class Task4_quicksort_PivotR {

    //TODO(VI må forklare godt hva Collection.Swap er og hvorfor vi bruker det heller enn å lage vår egen swap func)

    public static int countComparisons = 0;

    void main() {
        ArrayList<Wine> wines = DataLoader.readFiles();

        quicksort(wines, 0, wines.size() - 1);

        IO.println("With the pivot as a random element, the number of comparisons to sort the array are: " + countComparisons);
    }

    /*
     * SOURCECODE QUICKSORT CODE
     * Title: Quicksort
     * Author: kartik (Manager: geeksforgeeks)
     * Source: https://www.geeksforgeeks.org/dsa/quick-sort-algorithm/
     * Date: 2025
     * Publisher name: Geeksforgeeks
     *
     * This code has been reworked to be used with ArrayList of the alcohol in from the wines,
     * Also we have decided to use functions from the Collections library for readabillity (explained more in depth in report)
     * */

    public static void quicksort(ArrayList<Wine> wines, int low, int high) {

        if (low < high) {

            int pIndex = partition(wines, low, high);

            quicksort(wines, low, pIndex - 1);
            quicksort(wines, pIndex + 1, high);
        }
    }

    public static int partition(ArrayList<Wine> wines, int low, int high) {

        Random random = new Random();
        int randIndex = random.nextInt(high - low + 1) + low;
        Collections.swap(wines, randIndex, high);
        double pivot = wines.get(high).alcohol();

        int leftIndex = low - 1;

        for (int rightIndex = low; rightIndex < high; rightIndex++){

            countComparisons++;

            if (wines.get(rightIndex).alcohol() < pivot) {
                leftIndex++;
                Collections.swap(wines, leftIndex, rightIndex);
            }

        }

        Collections.swap(wines, leftIndex + 1, high);

        return leftIndex + 1;
    }
}
