package day2406;
import java.io.File;
public class Filehandle1 {

	public static void main(String[] args) {
		File f= new File("sample2.txt");
		try {
			if(f.createNewFile()) {
				System.out.println("File Created Successfully");
			}
			else {
				System.out.println("File Already Exists");
			}
		}
		catch(Exception e) {
			System.out.println("Exception Occurs "+e);
		}
		
		

	}

}
