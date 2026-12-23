package TextPkg;

import java.util.Scanner;

public class TestPrime {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        int n= scanner.nextInt();
        Boolean isPrime=n>1;


        for (int i=2;i<n;i++)
        {
            if(n%i==0)
            {
                isPrime=false;
                break;
            }

        }

        if(isPrime==false)
        {
            System.out.println("Not a prime number");
        }
        else if(isPrime==true)
        {
            System.out.println("prime number");
        }

    }
}
