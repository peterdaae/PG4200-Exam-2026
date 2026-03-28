import java.util.ArrayList;

public class DataPrint {
    ArrayList<Wine> wines = DataLoader.readFiles();

    void printWineTables(){
        IO.println("Both wine table contents");
        for(Wine wine : wines){
            IO.println(wine);
        }
    }
}
