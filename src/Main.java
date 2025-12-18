import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<String> employees = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader("employees.txt"))) {
            String line;

            while ((line = reader.readLine()) != null) {
                employees.add(line);
            }

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            return;
        }

        Collections.sort(employees, Collections.reverseOrder());

        System.out.println("Employees sorted from Z to A (duplicates preserved):");
        for (String employee : employees) {
            System.out.println(employee);
        }
    }
}