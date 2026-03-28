import java.util.ArrayList;

public class DataPrint {
    String redWineFilePath = "src/main/resources/winequality-red.csv";
    String whiteWineFilePath = "src/main/resources/winequality-white.csv";

    ArrayList<Wine> wineRed = DataLoader.readFile(redWineFilePath);
    ArrayList<Wine> winesWhite = DataLoader.readFile(whiteWineFilePath);

    void printWineTables(){
        IO.println("Red wine Table contents");
        for(Wine wine : wineRed){
            IO.println(wine);
        }
        IO.println("\nWhite wine Table contents");
        for(Wine wine : winesWhite){
            IO.println(wine);
        }
    }
}
