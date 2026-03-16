package basics;

public class MaxValueM1 {
	public static void main(String[] args) {
		int[] ar= {-1,-2,-3,-4,-5};
		int max = Integer.MIN_VALUE;
		int min = Integer.MAX_VALUE;
		for(int i=0;i<ar.length;i++) {
			if(ar[i]>max) {
				max=ar[i];
			}
			if(ar[i]<min) {
				min=ar[i];
			}
		}
		System.out.println("Maximum Value is: "+max);
		System.out.println("Minimum Value is: "+min);
		System.out.println(" ");
	}
}
