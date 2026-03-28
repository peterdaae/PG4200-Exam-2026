import com.opencsv.CSVParserBuilder;
import com.opencsv.CSVReader;
import com.opencsv.CSVReaderBuilder;
import com.opencsv.exceptions.CsvValidationException;

import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class DataLoader {
    static ArrayList<Wine> readFile(String wineFilePath) {
        // List to store all wines from the CSV file
        ArrayList<Wine> wines = new ArrayList<>();

        try (CSVReader reader = new CSVReaderBuilder(new FileReader(wineFilePath)).withCSVParser(new CSVParserBuilder().withSeparator(';').build()).build()) {
            String[] row;

            // Skip header row
            String[] columnTitle = reader.readNext();

            // Loop through the CSV file one row at a time
            while ((row = reader.readNext()) != null) {
                // Create a new Wine object from the current row
                Wine wine = new Wine(
                        Double.parseDouble(row[0]),
                        Double.parseDouble(row[1]),
                        Double.parseDouble(row[2]),
                        Double.parseDouble(row[3]),
                        Double.parseDouble(row[4]),
                        Double.parseDouble(row[5]),
                        Double.parseDouble(row[6]),
                        Double.parseDouble(row[7]),
                        Double.parseDouble(row[8]),
                        Double.parseDouble(row[9]),
                        Double.parseDouble(row[10]),
                        Double.parseDouble(row[11])
                );
                // Add the Wine object to the list
                wines.add(wine);
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + wineFilePath);
        } catch (CsvValidationException e) {
            System.err.println("Error validating CSV file: " + wineFilePath);
        }
        return wines;
    }

    ArrayList<Wine> loadRedWineData = DataLoader.readFile("src/main/resources/winequality-red.csv");
    ArrayList<Wine> loadWhiteWineData = DataLoader.readFile("src/main/resources/winequality-white.csv");

    void loaDWineData() {
        for (Wine redWine : loadRedWineData) {
            // do something with each red wine
            System.out.println(redWine);
        }
        System.out.println("\n");
        for (Wine whiteWine : loadWhiteWineData) {
            // do something with each red wine
            System.out.println(whiteWine);
        }

    }
}
