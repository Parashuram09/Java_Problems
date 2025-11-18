import java.util.Scanner;
public class Main
{
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter a Number : ");
		int n=sc.nextInt();
		System.out.print("Given Number : "+n+" is "+isPrime(n));
	}
	public static String  isPrime(int n)
	{
	    for(int i=2;i<Math.sqrt(n);i++)
	    {
	        if(n%i==0)
	        {
	            return "Not a Prime Number";
	        }
	    }
	    return "Prime Number";
	}
}
