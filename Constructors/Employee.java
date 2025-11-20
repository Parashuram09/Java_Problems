import java.util.*;
class Employee{
    static Scanner sc=new Scanner(System.in);
    int Emp_id;
    String Emp_name;
    double Emp_sal;
    Employee(int eid, String ename, double esal)
    {
        Emp_id=eid;
        Emp_name=ename;
        Emp_sal=esal;
    }
    public void display()
    {
        System.out.println(Emp_id+" "+Emp_name+" "+Emp_sal);
    }
}
public class Main{
    public static void main(String args[])
    {
        Employee obj=new Employee(Employee.sc.nextInt(),Employee.sc.next(),Employee.sc.nextDouble());
        obj.display();
    }
}

/*
Output:-
100
Ramesh
35000.0
100 Ramesh 35000.0
*/