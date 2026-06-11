

import java.util.Scanner;

public class array_traversal {
	
	public static int absoluteSum(int[] ar)
	{
		int sum=0;
		for(int i=0;i<ar.length;i++)
		{
			sum = sum+Math.abs(ar[i]);
		}
		
		return sum;
		}
	

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int N=scan.nextInt();
		int[] ar=new int[N];
		
		for(int i=0;i<ar.length;i++)
		{
			ar[i]=scan.nextInt();
		}
		
		int result=absoluteSum(ar);
		System.out.print(result);
	}

}
