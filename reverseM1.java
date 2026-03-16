package basics;

import java.util.Arrays;

public class reverseM1 {
	static void reverseArray(int [] ar,int left,int right) {
		while(left>right) {
			int temp=ar[left];
			ar[left]=ar[right];
			ar[right]=temp;
			left++;
			right--;
		}
	}
	public static void main(String[]args) {
		int[] ar= {1,2,3,4,5,6,7,8,9,10};
		reverseArray(ar,0,4);
		System.out.println(Arrays.toString(ar));
	}
}
