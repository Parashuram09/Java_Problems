import java.util.*;
class Construcor{
    static Scanner sc=new Scanner(System.in);
        Construcor()
        {
            System.out.println("Constructor is a specially defined Method, which is used to initailize objects");
        }
        Construcor(int n)
        {
            System.out.println(n);
        }
        Construcor(float f, boolean b){
            System.out.println(f+" "+b);
        }
}
public class Main{
    public static void main(String args[])
    {
        Construcor obj1=new Construcor();
        Construcor obj2=new Construcor(Construcor.sc.nextInt());
        Construcor obj3=new Construcor(Construcor.sc.nextFloat(),Construcor.sc.nextBoolean());
    }
}

/*
Output:-
Constructor is a specially defined Method, which is used to initailize objects
10
10
3.45
true
3.45 true
*/
    