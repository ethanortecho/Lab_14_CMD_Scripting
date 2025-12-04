import javax.swing.*;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;

import static java.nio.file.StandardOpenOption.CREATE;

/**
 * FileInspector - reads a text file and displays statistics
 * Lab 12 Part 1
 */
public class FileInspector {
    public static void main(String[] args) {
        JFileChooser chooser = new JFileChooser();
        File selectedFile;
        String rec = "";

        // Variables to track statistics
        int lineCount = 0;
        int wordCount = 0;
        int charCount = 0;
        String fileName = "";

        try {
            // Set current directory to src folder
            File workingDirectory = new File(System.getProperty("user.dir") + "/src");
            chooser.setCurrentDirectory(workingDirectory);

            if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
                selectedFile = chooser.getSelectedFile();
                fileName = selectedFile.getName();
                Path file = selectedFile.toPath();

                // Use BufferedReader to read the file line by line
                InputStream in = new BufferedInputStream(Files.newInputStream(file, CREATE));
                BufferedReader reader = new BufferedReader(new InputStreamReader(in));

                // Read file line by line
                while (reader.ready()) {
                    rec = reader.readLine();

                    // Echo the line to screen
                    System.out.println(rec);

                    // Count the line
                    lineCount++;

                    // Count words in the line (split by whitespace)
                    if (rec.trim().length() > 0) {
                        String[] words = rec.trim().split("\\s+");
                        wordCount += words.length;
                    }

                    // Count characters in the line
                    charCount += rec.length();
                }

                reader.close(); // Close the file

                // Print summary report
                System.out.println("\nFile name: " + fileName);
                System.out.println("Number of lines: " + lineCount);
                System.out.println("Number of words: " + wordCount);
                System.out.println("Number of characters: " + charCount);

            } else {
                System.out.println("No file selected!!! ... exiting.\nRun the program again and select a file.");
            }

        } catch (FileNotFoundException e) {
            System.out.println("File not found!!!");
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}