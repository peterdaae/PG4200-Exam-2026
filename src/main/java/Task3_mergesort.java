import java.util.ArrayList;

public class Task3_mergesort {

    public static int mergeCount = 0;

    static void main() {

        ArrayList<Wine> wines = DataLoader.readFiles();
        Timer timer = new Timer();


        mergeSort(wines);

        IO.println("Amount of merges needed to sort CSV: " + mergeCount);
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
        mergeCount++;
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
