import java.util.Scanner;
public class Main{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter two numbers : ");
        int a=sc.nextInt();
        int b=sc.nextInt();
        System.out.print("GCD of "+a+" "+b+" is : "+gcd(a,b));
    }
    public static int gcd(int a, int b)
    {
        int ans=0;
        if(b<a)
        {
            a=a+b-(b=a);
        }
        for(int i=a;i>=1;i--)
        {
            if(a%i==0 && b%i==0)
            {
                ans=i;
                break;
            }
        }
        return ans;
    }
}