import java.util.*;
class ConstructorChaining{
    static Scanner sc=new Scanner(System.in);
    ConstructorChaining()
    {
        System.out.println("Default Constructor");
    }
    ConstructorChaining(int n)
    {
        this();
        System.out.println(n);
    }
    ConstructorChaining(float f, long l)
    {
        this(sc.nextInt());
        System.out.println(f+" "+l);
    }
}
public class Main{
    public static void main(String args[])
    {
        new ConstructorChaining(ConstructorChaining.sc.nextFloat(),ConstructorChaining.sc.nextLong());
    }
}

/*
Output:-
565.43
98723
25
Default Constructor
25
565.43 98723
*/