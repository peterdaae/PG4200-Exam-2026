import com.opencsv.CSVParserBuilder;
import com.opencsv.CSVReader;
import com.opencsv.CSVReaderBuilder;
import com.opencsv.exceptions.CsvValidationException;

import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class DataLoader {
    static ArrayList<Wine> readFiles() {
        String wineRedFilePath = "src/main/resources/winequality-red.csv";
        String wineWhiteFilePath = "src/main/resources/winequality-white.csv";
        ArrayList<Wine> wines = new ArrayList<>();
        readFileIntoList(wineRedFilePath, wines);
        readFileIntoList(wineWhiteFilePath, wines);
        return wines;
    }

    private static void readFileIntoList(String path, ArrayList<Wine> wines) {
        try (CSVReader reader = new CSVReaderBuilder(new FileReader(path))
                .withCSVParser(new CSVParserBuilder().withSeparator(';').build())
                .build()) {

            reader.readNext(); // skip header
            String[] row;
            while ((row = reader.readNext()) != null) {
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
                wines.add(wine);
            }
        } catch (IOException | CsvValidationException e) {
            System.err.println("Error reading file " + path + ": " + e.getMessage());
        }

    }

    ArrayList<Double> getAllAlcohol() {
        ArrayList<Double> allAlcohol = new ArrayList<>();

        // Read both files and get the combined list
        ArrayList<Wine> wines = readFiles();

        // Add alcohol value from every wine
        for (Wine wine : wines) {
            allAlcohol.add(wine.alcohol()); // or wine.getAlcohol() if your accessor is named that
        }

        return allAlcohol;
    }
}
