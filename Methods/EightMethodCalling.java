import java.util.*;
public class Main
{
    static Scanner sc=new Scanner(System.in);
    static Main obj=new Main();
    void m1()
    {
    System.out.println("I am from m1()");
    }
    static void m2()
    {
        obj.m1();
        System.out.println("I am from m2()");
    }
    void m3(int a)
    {
        Main.m2();
        System.out.println(a);
    }
    static void m4(long b)
    {
        obj.m3(sc.nextInt());
        System.out.println(b);
    }
    String m5()
    {
        Main.m4(sc.nextLong());
        return sc.next();
    }
    static float m6()
    {
        System.out.println(obj.m5());
        return sc.nextFloat();
    }
    long m7(boolean x)
    {
        System.out.println(Main.m6());
        System.out.println(x);
        return sc.nextLong();
    }
    static double m8(char d)
    {
        System.out.println(obj.m7(sc.nextBoolean()));
        return sc.nextDouble();
    }
    public static void main(String args[])
    {
        System.out.println(Main.m8(sc.next().charAt(0)));
    }
}