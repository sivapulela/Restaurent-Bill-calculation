class Main
{
    public static void main(String[] args)
{
      String r="AK BIRIYANI";
      String a="Somaiah Nagar,Jagathgiri Gutta,Hyderabad,500021";
      String p="9886932481";
      System.out.println("       Restaurent Name :"+r);
      System.out.println("    Adress             :"+a);
      System.out.println("Phone NUmber           :"+p);
      System.out.println("--------------------------------------------------------------------------");
      System.out.println("Item                    Price                  Quantity             Total");
       System.out.println("--------------------------------------------------------------------------");
      String i1="chicken65",i2="dum_biriyani",i3="fish_biriyani",i4="water_bottel",i5="ice_cream";
      int p1=200,p2=150,p3=300,p4=20,p5=50;
      int q1=5,q2=3,q3=5,q4=3,q5=7;
      int t1=p1*q1,t2=p2*q2,t3=p3*q3,t4=p4*q4,t5=p5*q5;
      int t=t1+t2+t3+t4+t5;
      double cgst=t*(9.0/100),sgst=t*(9.0/100),tax=t*(18.0/100),bill=t+cgst+sgst+tax,dis=bill*(15.0/100);
      float f=(float)(bill-dis);
      System.out.println(i1+'\t'+'\t'+ p1+'\t'+'\t'+'\t'+q1+'\t'+'\t'+'\t'+t1);
      System.out.println(i2+'\t'+'\t'+p2+'\t'+'\t'+'\t'+q2+'\t'+'\t'+'\t'+t2);
      System.out.println(i3+'\t'+'\t'+p3+'\t'+'\t'+'\t'+q3+'\t'+'\t'+'\t'+t3);
      System.out.println(i4+'\t'+'\t'+p4+'\t'+'\t'+'\t'+q4+'\t'+'\t'+'\t'+t4);
      System.out.println(i5+'\t'+'\t'+p5+'\t'+'\t'+'\t'+q5+'\t'+'\t'+'\t'+t4);
      System.out.println("--------------------------------------------------------------------------");
      System.out.println("Total"+'\t'+'\t'+'\t'+'\t'+'\t'+'\t'+'\t'+'\t'+'\t'+t);
      System.out.println("CGST(9%)"+'\t'+'\t'+'\t'+'\t'+'\t'+'\t'+'\t'+'\t'+cgst);
      System.out.println("SGST(9%)"+'\t'+'\t'+'\t'+'\t'+'\t'+'\t'+'\t'+'\t'+sgst);
      System.out.println("Tax(18%)"+'\t'+'\t'+'\t'+'\t'+'\t'+'\t'+'\t'+'\t'+tax);
      System.out.println("--------------------------------------------------------------------------");
      System.out.println("Bill"+'\t'+'\t'+'\t'+'\t'+'\t'+'\t'+'\t'+'\t'+'\t'+bill);
      System.out.println("Discount(15%)"+'\t'+'\t'+'\t'+'\t'+'\t'+'\t'+'\t'+'\t'+dis);
      System.out.println("--------------------------------------------------------------------------");
      System.out.println("Final Bill"+'\t'+'\t'+'\t'+'\t'+'\t'+'\t'+'\t'+'\t'+f);
              String payment_mode="online";
        String k="upi";
        String s="phone_pay";
        double d=0.0;
        double amount=3884.16;
        if(payment_mode=="online")
        {
            if(k=="upi")
            {
                if(s=="phone_pay")
                    d=f*(25.0/100);
                else if(s=="google_pay")
                    d=f*(20.0/100);
                else if(s=="paytm")
                    d=f*(18.0/100);
                else if(s=="other_apps")
                    d=f*(16.0/100);
            }
        }
        else if(payment_mode=="offline")
        {
            if(k=="card")
            {
                if(s=="debit_card")
                    d=f*(15.0/100);
                else if(s=="credit_card")
                    d=f*(10.0/100);
            }
        }
         System.out.println(s+'\t'+'\t'+'\t'+'\t'+'\t'+'\t'+'\t'+'\t'+d);
         System.out.println("Final"+'\t'+'\t'+'\t'+'\t'+'\t'+'\t'+'\t'+'\t'+'\t'+(f-d));
      System.out.println("--------------------------------------------------------------------------");

      System.out.println(" "+'\t'+'\t'+'\t'+"Thank u for visiting");
      System.out.println(" "+'\t'+'\t'+'\t'+'\t'+"Visit Again");
}
}