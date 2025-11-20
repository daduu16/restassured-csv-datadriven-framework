package utils;

import org.testng.annotations.DataProvider;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class CSVUtils {

    @DataProvider(name = "productData")
    public static Object[][] readCsv() {

        List<Object[]> data = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader("C:\\\\Users\\\\bakir.gahramanov\\\\IdeaProjects\\\\PostApi\\\\src\\\\test\\\\resources\\\\products_test_data.csv"))) {

            String line;
            br.readLine(); // skip header

            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                data.add(values);
            }

        } catch (Exception e) {
            throw new RuntimeException("CSV reading error: " + e.getMessage());
        }

        return data.toArray(new Object[0][]);
    }
}
