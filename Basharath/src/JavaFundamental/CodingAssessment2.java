package JavaFundamental;
import java.util.Scanner;
public class CodingAssessment2 {

	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("Enter number of values to store: ");
		int n=s.nextInt();
		int[] arr = new int[n];
		System.out.println("Enter Values: ");
		for(int i=0;i<n;i++) {
			arr[i] = s.nextInt();
		}
		for(int i=0;i<n;i++) {
			boolean isduplicate = false;
			for(int j=0;j<i;j++) {
				if(arr[i] == arr[j]) {
					isduplicate = true;
					break;
				}
			}
			if(!isduplicate) {
				System.out.println(arr[i]);
			}
		}
		s.close();
	}
}
