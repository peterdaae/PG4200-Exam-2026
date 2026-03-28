import java.util.ArrayList;

public class Task2_insertionsort {
    static void main() {

        ArrayList<Wine> wines = DataLoader.readFiles();
        Timer timer = new Timer();

        timer.startTimer();
        insertionSort(wines);
        timer.stopTimer();

        IO.println("Time taken to sort array: " + timer.timeElapsedMicros() + " micro seconds.");
    }

    public static void insertionSort(ArrayList<Wine> wines) {
        int i, j;


        for (i = 1; i < wines.size(); i++) {

            Wine currentWine = wines.get(i);
            j = i;


            while (j > 0 && wines.get(j - 1).alcohol() > currentWine.alcohol()) {
                wines.set(j, wines.get(j - 1));
                j--;
            }


            wines.set(j, currentWine);
        }
    }

}
