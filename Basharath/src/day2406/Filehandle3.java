package day2406;
import java.io.FileReader;
import java.io.FileWriter;
public class Filehandle3 {

	public static void main(String[] args) {
		try {
			FileReader fr = new FileReader("sample1.txt");
			FileWriter fw = new FileWriter("copytxt.txt",true);
			int s;
			while((s=fr.read()) != -1) {
				fw.write(s);
			}
			fr.close();
			fw.close();
		}
		catch(Exception e) {
			System.out.println(e);
		}
		
		

	}

}
