import java.util.ArrayList;

public class Task1_bubblesort_optimised {

    static void main() {

        ArrayList<Wine> wines = DataLoader.readFiles();
        Timer timer = new Timer();

        timer.startTimer();
        bubbleSort(wines);
        timer.stopTimer();

        IO.println("Time taken to sort array: " + timer.timeElapsedMicros() + " micro seconds.");

    }

    //KILDER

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
