import java.util.ArrayList;
import java.util.Collections;

public class Task4_quicksort_PivotL {

    //TODO(VI må forklare godt hva Collection.Swap er og hvorfor vi bruker det heller enn å lage vår egen swap func)

    public static int countComparisons = 0;

    void main() {
        ArrayList<Wine> wines = DataLoader.readFiles();
        quicksort(wines, 0, wines.size() - 1);
        IO.println("With the pivot as the last element, the number of comparisons to sort the array are: " + countComparisons);
    }

    public static void quicksort(ArrayList<Wine> wines, int low, int high) {

        if (low < high) {

            int pIndex = partition(wines, low, high);

            quicksort(wines, low, pIndex - 1);
            quicksort(wines, pIndex + 1, high);
        }

    }

    public static int partition(ArrayList<Wine> wines, int low, int high) {

        double pivot = wines.get(high).alcohol();

        int leftIndex = low - 1;

        for (int rightIndex = low; rightIndex < high; rightIndex++) {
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
