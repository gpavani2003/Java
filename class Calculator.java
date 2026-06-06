class Calculator
{
String name="casio";
double price=1400;
intadd(){
int sum=10+40;
retun sum;
}
int mul(){
int n=10*20;
return n;
}
public static void main(String[] args)
{
Calculator c=new Calculator();
int sum=c.add();
int product=c.mul();
System.out.println("Sum is "+sum);
System.out.println("Product is "+product);
}
}