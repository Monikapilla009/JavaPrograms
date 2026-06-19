package IOStreams;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class FileStates {

    public static void main(String[] args) {

        int lineCount = 0, wordCount = 0, charCount = 0;

        try (BufferedReader br = new BufferedReader(new FileReader("notes.txt"))) {

            String line;

            while ((line = br.readLine()) != null) {

                lineCount++;
                charCount += line.length();

                String[] words = line.split("\\s+");
                wordCount += words.length;
            }

            System.out.println("Lines: " + lineCount);
            System.out.println("Words: " + wordCount);
            System.out.println("Characters: " + charCount);

        } catch (IOException e) {
            System.out.println("Error Reading File");
        }
    }
}