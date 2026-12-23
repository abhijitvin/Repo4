package TextPkg;

import java.util.Locale;

public class ReverseInteger {
    public static void main(String[] args) {
        int num=45654; //4*10 +digit // num=num/10
        String inputString="welcome to jungle";
        String reversedString="";
        String CapReversed="";

        int reversed=0;
        int a=10,b=5;

        a=a+b; //15

        b=a-b; //15-5 = 10
        a=a-b; //15-10 = 5

        while(num!=0)
        {
            int digit=num%10;
            reversed=reversed*10+digit;
            num=num/10;
        }
        System.out.println(reversed);

        //Make First letter of word Capital
        for(String s:inputString.split(" ")) {

            reversedString += s.substring(0,1).toUpperCase()+ s.substring(1)+" ";


        }
        CapReversed += new StringBuilder(reversedString).reverse();

       System.out.println(CapReversed.trim());

    }
}
