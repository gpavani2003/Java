class Flipkart
{
    double buyProduct(double price,double qty)
    {
        double sum=price*qty;
        return sum;
    }
    double clacInstallment(double total,int nom)
    {
        double amt=total/nom;
        return amt;
    }
    public static void main(String[] args)
    {
        Flipkart f=new Flipkart();
        double t=f.buyProduct(2000,6);
        System.out.println("Total amount is "+t);
        double iamt=f.clacInstallment(t,6);
        System.out.println("Installment amount is "+iamt);
    }

}