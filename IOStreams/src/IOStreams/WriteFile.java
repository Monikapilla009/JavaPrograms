package IOStreams;

import java.io.FileWriter;
import java.io.IOException;

public class WriteFile {
	public static void main (String[] args) {
		try(FileWriter fw = new FileWriter ("student.txt")){
			fw.write("Raja is learning java\n");
			fw.write("Day1: Interace done");
			System.out.println("File Written successfully");
		}catch(IOException e) {
			System.out.println("Error: "+ e.getMessage());
		}

	}

}