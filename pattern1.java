package basics;

import java.util.Scanner;

public class pattern1 {
	public static void main(String[] args) {
		try (Scanner sc = new Scanner(System.in)) {
			System.out.println("Enter the value: ");
			int n=sc.nextInt();
			int sum=0;
			while(n>0) {
				int last=n%10;
				sum=sum+last;
				n=n/10;
			}
			System.out.println(sum);
		}
	}
}
