import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

import static java.nio.file.StandardOpenOption.CREATE;

/**
 * DataSaver - collects user data and saves to CSV file
 * Lab 12 Part 2
 */
public class DataSaver {
    public static void main(String[] args) {
        Scanner pipe = new Scanner(System.in);
        ArrayList<String> records = new ArrayList<>();
        boolean done = false;
        int idCounter = 1;

        // Loop to collect multiple records
        do {
            // Collect data using SafeInput
            String firstName = SafeInput.getNonZeroLenString(pipe, "Enter First Name");
            String lastName = SafeInput.getNonZeroLenString(pipe, "Enter Last Name");

            // Format ID number as 6-digit string with leading zeros
            String idNumber = String.format("%06d", idCounter);

            String email = SafeInput.getNonZeroLenString(pipe, "Enter Email");
            int yearOfBirth = SafeInput.getRangedInt(pipe, "Enter Year of Birth", 1900, 2024);

            // Create CSV record
            String record = firstName + ", " + lastName + ", " + idNumber + ", " + email + ", " + yearOfBirth;
            records.add(record);

            idCounter++;

            // Ask if user wants to add another record
            done = !SafeInput.getYNConfirm(pipe, "Do you want to add another record?");

        } while (!done);

        // Get filename and save to CSV
        String fileName = SafeInput.getNonZeroLenString(pipe, "Enter filename for CSV (without extension)");
        fileName = fileName + ".csv";

        // Use working directory to save in src folder
        File workingDirectory = new File(System.getProperty("user.dir"));
        Path file = Paths.get(workingDirectory.getPath() + "/src/" + fileName);

        try {
            // Use BufferedWriter to write the file
            OutputStream out = new BufferedOutputStream(Files.newOutputStream(file, CREATE));
            BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(out));

            // Write each record to the file
            for (String rec : records) {
                writer.write(rec, 0, rec.length());
                writer.newLine();
            }

            writer.close(); // Close the file to flush buffer
            System.out.println("Data file written!");

        } catch (IOException e) {
            System.out.println("Error writing file!!!");
            e.printStackTrace();
        }
    }
}