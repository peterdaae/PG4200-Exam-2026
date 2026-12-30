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
        mergeSort(wines2);
        IO.println("Amount of merges (shuffled): " + countMerges);

        // Same amount of merges because merge sort does not depend on the order of the elements.
        // Always divides lists in half recursively until each sublist is only 1 element. Then
        // merges back in an ordered way. Even though shuffling may change how many comparisons happen
        // it doesn't change the amount of merge operations.
    }

    /*
     * SOURCECODE MERGESORT CODE
     * Title: Mergesort
     * Author: kartik (Manager: geeksforgeeks)
     * Source: https://www.geeksforgeeks.org/dsa/merge-sort/
     * Date: 2025
     * Publisher name: geeksforgeeks
     *
     * Code has been rewritten to be used with ArrayList of wines alcohol content
     * */

    public static void mergeSort(ArrayList<Wine> wines) { // Recursively splits list into sublists until 1 element.

        int n = wines.size();

        if (n <= 1) {
            return;
        } // If the list is of 1 element stop.

        int middleIndex = n / 2;
        ArrayList<Wine> leftHalf = new ArrayList<>();
        ArrayList<Wine> rightHalf = new ArrayList<>();

        for (int i = 0; i < middleIndex; i++) { //Split loops
            leftHalf.add(wines.get(i));
        }

        for (int i = middleIndex; i < n; i++) {
            rightHalf.add(wines.get(i));
        }

        mergeSort(leftHalf); // Recursive call
        mergeSort(rightHalf);

        // Merge the sorted halves together
        merge(wines, leftHalf, rightHalf);

    }

    public static void merge(ArrayList<Wine> wines, ArrayList<Wine> leftHalf, ArrayList<Wine> rightHalf) {
        countMerges++;
        int leftIndex = 0, rightIndex = 0, currentIndex = 0;

        while (leftIndex < leftHalf.size() && rightIndex < rightHalf.size()) { //Check elements from both lists
            if (leftHalf.get(leftIndex).alcohol() < rightHalf.get(rightIndex).alcohol()) { //Compares elements from both halves and
                                                                                           // places the smallest one into the final list.
                wines.set(currentIndex, leftHalf.get(leftIndex));
                leftIndex++; // Moves index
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
