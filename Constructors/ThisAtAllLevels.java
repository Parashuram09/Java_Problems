import java.util.*;
class ThisAtAllLevels{
    static Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    String m1(int n)
    {
        System.out.println(n);
        System.out.println(this.n);
        return sc.next();
    }
    String m1(boolean b)
    {
        System.out.println(b);
        System.out.println(this.m1(sc.nextInt()));
        return sc.next();
    }
    ThisAtAllLevels()
    {
        System.out.println("Default Constructor");
        System.out.println(this.m1(sc.nextBoolean()));
    }
    ThisAtAllLevels(float f)
    {
        this();
        System.out.println(f);
    }
}
public class Main{
    public static void main(String args[])
    {
        ThisAtAllLevels obj=new ThisAtAllLevels(ThisAtAllLevels.sc.nextFloat());
    }
}

/*
Output:-
35.3
10
Default Constructor
true
true
20
20
10
ram
ram
raju
raju
35.3
*/
