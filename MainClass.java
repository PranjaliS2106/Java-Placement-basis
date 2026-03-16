package basics;

import java.util.Scanner;

public class MainClass {
	public static void main(String[]args) {
		try (Scanner sc = new Scanner(System.in)) {
			System.out.println("Enter the value: ");
			int n=sc.nextInt();
			int sqrt=(int)Math.sqrt(n);
			int sum=0;
			for(int i=1;i<=sqrt;i++) {
				if(n%i==0) {
					System.out.print(i+" ");
				}
			}
			for(int i=sqrt;i>=1;i--) {
				if(n/i!=0 &&n/i!=i) {
					System.out.print(n/i+" ");	
				}
			}
			sum=sum+sqrt;
			System.out.println("Sum: "+sum);
		}		
	}
}
