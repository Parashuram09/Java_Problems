import java.util.*;
public class Main{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter two numbers : ");
        int a=sc.nextInt();
        int b=sc.nextInt();
        System.out.println("choose :  1)add 2)sub 3)mul 4)div 5)mod ");
        int choice=sc.nextInt();
        operations(a,b,choice);
    }
    public static void operations(int a, int b, int choice)
    {
        switch(choice)
        {
            case 1 : System.out.println(a+b);
                     break;
            case 2 : System.out.println(a-b);
                     break;
            case 3 : System.out.println(a*b);
                     break;
            case 4 : System.out.println(a/b);
                     break;
            case 5 : System.out.println(a%b);
                     break;
        }
    }
}