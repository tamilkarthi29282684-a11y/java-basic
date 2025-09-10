package sunlight;  
import java.io.FileReader;
import java.io.FileNotFoundException;
import java.util.Scanner;
public class FileReader  {
	public static void main(String[]args) {
		try {
			FileReader obj = new FileReader("C:\\Users\\ACT-C5-06\\Documents\\hello world.txt\");"
			Scanner s = new Scanner(obj);
			while(s.hasNextLine()) {
				String data = s.nextLine();
				System.out.println(data);
			}
			s.close();
		}
		catch(FileNotFoundException e) {
			System.out.println("An error oocured");
			e.printStackrace();
		}
}
