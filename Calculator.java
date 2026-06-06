class Calculator
{
String name="casio";
double price=1400;
void add(){
int sum=10+40;
System.out.println("The total:"+sum);
}
void mul(){
int n=10*20;
System.out.println("The product:"+n);
}
public static void main(String[] args)
{
Calculator c=new Calculator();
c.add();
c.mul();
}
}