import java.util.ArrayList;
import java.util.Collections;

public class Task4_quicksort_PivotL {


    public static int countComparisons = 0;

    void main() {
        ArrayList<Wine> wines = DataLoader.readFiles();
        quicksort(wines, 0, wines.size() - 1);
        IO.println("With the pivot as the last element, the number of comparisons to sort the array are: " + countComparisons);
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

    //Sorts the wines between positions low and high by alcohol content using the quick sort recursively
    public static void quicksort(ArrayList<Wine> array, int low, int high) {
        if (low < high){
            int pIndex = partition(array, low, high);
            quicksort(array, low, pIndex - 1);
            quicksort(array, pIndex + 1, high);
        }
    }

    public static int partition(ArrayList<Wine> array, int low, int high) {
        double pivot = array.get(high).alcohol();
        int leftIndex = low - 1;
        for (int rightIndex = low; rightIndex < high; rightIndex++) {
            countComparisons++;
            if (array.get(rightIndex).alcohol() < pivot) {
                leftIndex++;
                Collections.swap(array, leftIndex, rightIndex);
            }
        }
        Collections.swap(array, leftIndex + 1, high);
        return leftIndex + 1;
    }
}
