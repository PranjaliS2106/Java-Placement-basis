package basics;

public class StrongNo {
	public static int factorial(int n) {
		int fact=1;
		for(int i=1;i<=n;i++) {
			fact*=i;
		}
		return fact;
	}
	public static void main(String[]args) {
		int a =145;
		int temp=a;
		int sum=0;
		while(a>0) {
			int b=a%10;
			System.out.println(b);
			sum=sum+factorial(b);
			a=a/10;
		}
		System.out.println(sum);
		if(sum==temp) {
			System.out.println("It is a Strong Number!");
		}
		else {
			System.out.println("Not a strong Number");
		}
	}

}
