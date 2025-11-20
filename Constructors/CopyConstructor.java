import java.util.*;
class CopyConstructor{
    static Scanner sc=new Scanner(System.in);
    CopyConstructor(int n)
    {
        System.out.println(n);
    }
    CopyConstructor(CopyConstructor obj)
    {
        System.out.println(obj);
    }
}
public class Main{
    public static void main(String args[])
    {
        CopyConstructor obj=new CopyConstructor(CopyConstructor.sc.nextInt());
        CopyConstructor obj1=new CopyConstructor(obj);
    }
}

/*
Output:-
123
123
CopyConstructor@33909752
*/