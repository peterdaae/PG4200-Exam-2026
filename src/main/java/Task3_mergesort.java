import java.util.ArrayList;
import java.util.Collections;

public class Task3_mergesort {

    public static int countMerges = 0;

    static void main() {

        ArrayList<Wine> originalWines = DataLoader.readFiles();

        // Unshuffled wines.
        ArrayList<Wine> wines1 = new ArrayList<>(originalWines); //Makes a copy of the original
        countMerges = 0;
        mergeSort(wines1);
        IO.println("Amount of merges (unshuffled): " + countMerges);

        // Shuffled wines.
        ArrayList<Wine> wines2 = new ArrayList<>(originalWines); //Makes a copy of the original
        Collections.shuffle(wines2);
        countMerges = 0;
        mergeSort(wines1);
        IO.println("Amount of merges (shuffled): " + countMerges);
    }

    // KILDER

    public static void mergeSort(ArrayList<Wine> wines) {

        int n = wines.size();

        if (n <= 1) {
            return;
        }

        int middleIndex = n / 2;
        ArrayList<Wine> leftHalf = new ArrayList<>();
        ArrayList<Wine> rightHalf = new ArrayList<>();

        for (int i = 0; i < middleIndex; i++) {
            leftHalf.add(wines.get(i));
        }

        for (int i = middleIndex; i < n; i++) {
            rightHalf.add(wines.get(i));
        }

        mergeSort(leftHalf);
        mergeSort(rightHalf);

        // Merge the sorted halves together
        merge(wines, leftHalf, rightHalf);

    }

    public static void merge(ArrayList<Wine> wines, ArrayList<Wine> leftHalf, ArrayList<Wine> rightHalf) {
        countMerges++;
        int leftIndex = 0, rightIndex = 0, currentIndex = 0;

        while (leftIndex < leftHalf.size() && rightIndex < rightHalf.size()) {
            if (leftHalf.get(leftIndex).alcohol() < rightHalf.get(rightIndex).alcohol()) {
                wines.set(currentIndex, leftHalf.get(leftIndex));
                leftIndex++;
                currentIndex++;
            } else {
                wines.set(currentIndex, rightHalf.get(rightIndex));
                rightIndex++;
                currentIndex++;
            }
        }

        // Adds remaining elements from left side
        while (leftIndex < leftHalf.size()) {
            wines.set(currentIndex, leftHalf.get(leftIndex));
            leftIndex++;
            currentIndex++;
        }
        // Adds remaining elements from right side
        while (rightIndex < rightHalf.size()) {
            wines.set(currentIndex, rightHalf.get(rightIndex));
            rightIndex++;
            currentIndex++;

        }
    }
}
