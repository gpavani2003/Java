class RBI{
double GST=7.5;
double m(){
return GST;
}
}
class SBI extends RBI{
double m(){
GST=GST+2.5;
return GST;
}
}
class Canara extends RBI{
double m(){
GST=GST+2.5;
return GST;
}
}
class ICICI extends RBI{
double m(){
GST=GST+6.5;
return GST;
}
public static void main(String[] args){
ICICI i=new ICICI();
double var=i.m();
System.out.println(var);
}
}
