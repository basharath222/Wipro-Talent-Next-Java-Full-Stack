package day1706;

public class Findmax {

	public static void main(String[] args) {
		int[] arr = {4, 8 ,12 ,14 ,7};
		int max = arr[0];
		int min = arr[0];
		for(int i=0;i<arr.length;i++) {
			if(max < arr[i]) {
				max = arr[i];
			}
			if(min > arr[i]) {
				min = arr[i];
			}
		}
		System.out.println("Max: "+max);
		System.out.println("Min: "+min);

	}

}
