package TextPkg;

import java.util.Scanner;

public class PrimeTest {

    public static void main(String[] args) {
        int num=2;
        int n=20;
        System.out.print("Please Enter a number: \t");
        Scanner input=new Scanner(System.in);
        int in= input.nextInt();
       //System.out.print("Entered number is:" +in);

        Boolean isPrime= in>1;

        while(num<in)
        {
            if(in%num==0)
            {
                isPrime=false;
            }
            num++;
        }
        if (isPrime==true)
        {
            System.out.println("Prime number");
        }
        if (isPrime==false)
        {
            System.out.println("Not a Prime number");
        }





    }
}

















//boolean isPrime = in >1;
//        while(num<in)
//        {
//        if(num==2)
//        {
//isPrime=true;
//        }
//
//        if (in % num == 0) //5 2,
//        {
//isPrime = false;
//        //num=num+1;
//        // System.out.println("Not a Prime number");
//        break;
//        }
//num++;
//        }
//
//        if(isPrime==true)
//        {System.out.println("Prime number");
//           }
//                   if(isPrime==false)
//        {System.out.println("Not a Prime number");}
//
//        input.close();