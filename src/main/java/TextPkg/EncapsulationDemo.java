package TextPkg;

interface BankAccountInterface
{
    void success();
   void deposit(double bal);
    void withdraw(double withdrawal);
}

class BankAccount implements BankAccountInterface{
     private String accountholder;
     private double balance;
     private String str;

     public String getName()
     {

         return str;

     }
     public void setName(String s)
     {
         str=s;
         System.out.println(str);
     }

      public BankAccount(String accountholder,double balance)
     {
         this.accountholder=accountholder;
         if(balance >0)
         {
             this.balance=balance;
         }

     }



     public void success()
     {
         System.out.println("Successfully updated !!");
     }

     public void deposit(double bal)
     {
        if (bal<=0)
        {
            System.out.println("Invalid Amount !!");
        }

        else
        {
            balance+=bal;
            System.out.println("Latest Balance :" +balance);
            success();
        }
     }

     public void withdraw(double withdrawal)
     {
         if (withdrawal<=0)
         {
             System.out.println("Invalid withdrawal Amount !!");
         }
         else
         {
             balance-=withdrawal;
             System.out.println("Latest Balance :" +balance);
         }
     }
 }

public class EncapsulationDemo {
    public static void main(String[] args)
    {
        BankAccount ba=new BankAccount("Abhijit",5000.0);
        ba.deposit(0);
        ba.deposit(1000);
        ba.withdraw(1000);
        ba.setName("Abhijit");
        ba.getName();
    }
}
