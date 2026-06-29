package day1706;

public class Sum_2ndmax {

	public static void main(String[] args) {
		int[] arr = {4, 1 ,2 ,14 ,7};
		int fmax = arr[0];
		int smax = arr[0];
		for(int i=0;i<arr.length;i++) {
			if(arr[i] > fmax) {
				smax= fmax;
				fmax = arr[i];
			}
			else if(arr[i] > smax && arr[i] < fmax) {
				smax = arr[i];
			}
		}
		System.out.println(fmax);
		System.out.println(smax);
	}

}
