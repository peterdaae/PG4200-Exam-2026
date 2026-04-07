import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;


public class Task4_quicksort_PivotM {

    //TODO(VI må forklare godt hva Collection.Swap er og hvorfor vi bruker det heller enn å lage vår egen swap func)

    public static int countComparisons = 0;
    void main(){
        ArrayList<Wine> wines = DataLoader.readFiles();
        quicksort(wines, 0, wines.size() - 1);
        IO.println("With the pivot as the median of the three elements, the number of comparisons to sort the array are: " + countComparisons);

    }

    public static void quicksort(ArrayList<Wine> array, int low, int high){
        if (low < high){
            int pIndex = partition(array, low, high);
            quicksort(array, low, pIndex - 1);
            quicksort(array, pIndex + 1, high);
        }
    }

    public static int partition(ArrayList<Wine> array, int low, int high){
        // choose a random index between low and high (inclusive)
        Random random = new Random();
        int randIndex = random.nextInt(high - low + 1) + low;

        // values for first, last and random
        double valueFirst = array.get(low).alcohol();
        double valueLast = array.get(high).alcohol();
        double valueRandom = array.get(randIndex).alcohol();

        // find median index among low, high, randIndex
        int medianIndex;
        if ((valueFirst <= valueLast && valueLast <= valueRandom) || (valueRandom <= valueLast && valueLast <= valueFirst)) {
            medianIndex = high;
        } else if ((valueLast <= valueFirst && valueFirst <= valueRandom) || (valueRandom <= valueFirst && valueFirst <= valueLast)) {
            medianIndex = low;
        } else {
            medianIndex = randIndex;
        }

        // move chosen median pivot to 'low' so the rest of the code can remain unchanged
        Collections.swap(array, low, medianIndex);

        double pivot = array.get(low).alcohol();
        int lIndex = low;

        for (int rIndex = low + 1; rIndex <= high; rIndex++) {
            countComparisons++;
            if (array.get(rIndex).alcohol() < pivot) {
                lIndex++;
                Collections.swap(array, lIndex, rIndex);
            }
        }

        Collections.swap(array, low, lIndex);
        return lIndex;
    }
}