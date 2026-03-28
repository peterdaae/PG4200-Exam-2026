import java.util.ArrayList;
import java.util.Collections;

public class Task2_insertionsort {
    static void main() {
        ArrayList<Wine> originalWines = DataLoader.readFiles();
        Timer timer1 = new Timer();
        Timer timer2 = new Timer();

        // Unshuffled wines
        ArrayList<Wine> wines1 = new ArrayList<>(originalWines); //Makes a copy of the original
        timer1.startTimer();
        insertionSort(wines1);
        timer1.stopTimer();
        IO.println("Time taken to sort array: " + timer1.timeElapsedMicros() + " micro seconds.");

        // Randomly Shuffled wines
        ArrayList<Wine> wines2 = new ArrayList<>(originalWines); //Makes a copy of the original
        Collections.shuffle(wines2);
        timer2.startTimer();
        insertionSort(wines2);
        timer2.stopTimer();
        IO.println("Time taken to sort array: " + timer2.timeElapsedMicros() + " micro seconds.");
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
