package basics;

import java.util.Arrays;

public class MaxValue {
	public static void main(String[] args) {
        int[] arr = {5, 10, 20, 1, 3, 6};
        System.out.println(Arrays.toString(arr));
        Arrays.sort(arr);
        System.out.println(Arrays.toString(arr));
        int max = arr[arr.length - 1];
        System.out.println("Maximum value is: " + max);
	}

}
