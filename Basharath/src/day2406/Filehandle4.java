package day2406;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
public class Filehandle4 {

	public static void main(String[] args) {
		try {
			BufferedWriter bw = new BufferedWriter(new FileWriter("sample2.txt"));
			BufferedReader br = new BufferedReader(new FileReader("sample2.txt"));
			bw.write("Hello");
			bw.newLine();
			bw.write("My");
			bw.newLine();
			bw.write("Name");
			bw.newLine();
			bw.write("Basharath");
			bw.close();
			
			String s;
			while((s=br.readLine()) != null) {
				System.out.println(s);
				
			}
			
		}
		catch(Exception e) {
			System.out.println("Exception Occurs "+e);
		}
		
		

	}

}
