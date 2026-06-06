class Calculator1
{
String name="casio";
double price=1400;
int add(){
int sum=10+40;
return sum;
}
int mul(){
int n=10*20;
return n;
}
public static void main(String[] args)
{
Calculator1 c=new Calculator1();
int sum=c.add();
System.out.println("Sum is "+sum);
int product=c.mul();
System.out.println("Product is "+product);
}
}