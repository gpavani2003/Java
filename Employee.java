public class Employee{
String name;
String department;
String empId;
static int Count=0;
public Employee(String name,String department){
this.name=name;
this.department=department;
this.empId="Emp00"+Count++;
}
void display(){
System.out.println("Name:"+name+"Department:"+department+"EmpId:"+empId);
}
} 
class Developer extends Employee{
int sal;
public Developer(String name,String department,int sal){
super(name,department);
this.sal=sal;
}
void display(){
super.display();
System.out.println("Salary:" +sal);
}
}
class Manager extends Employee{
int exp;
public Manager(String name ,String department ,int exp){
super(name,department);
this.exp=exp;
}
void display(){
super.display();
System.out.println("Experience:"+exp);
}
}
class Main{
public static void main(String[] args)
{
Manager m= new Manager("Dinga","Testing",5);
m.display();
Developer d=new Developer("Dingi","programmer",50000);
d.display();
}
}

