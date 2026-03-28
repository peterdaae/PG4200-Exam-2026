import java.util.ArrayList;

public class DataPrint {
    ArrayList<Wine> wines = DataLoader.readFiles();
    //Prints all table information of both csv files
    void printWineTables(){
        IO.println("Wine Tables Contents");
        for(Wine wine : wines){
            IO.println(wine);
        }
    }
}
