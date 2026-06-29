package day2406;
import java.io.FileWriter;
public class Filehandle2 {

	public static void main(String[] args) {
		
		try {
			FileWriter fw = new FileWriter("sample1.txt",true);
			fw.write("\nBasharath");
			fw.write("\nComputer");
			fw.write("\nWater Bottle");
			fw.write("\nMobile Phone");
			fw.close();
		}
		catch(Exception e) {
			System.out.println("Exception Occur: "+e);
		}

	}

}
