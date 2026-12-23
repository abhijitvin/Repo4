package TextPkg;

import java.util.Scanner;

public class ReverseString {

    public static String reversedString="";

    public static void main(String[] arg)
    {
        Scanner scanner=new Scanner(System.in);

        System.out.println("Please Enter your String :");
        String input= scanner.nextLine();
        System.out.println("Entered String :"+input);

        for (int i=input.length()-1;i>=0;i--)
        {
            reversedString += input.charAt(i);
        }

        System.out.println("Reversed String is :"+reversedString);

        if(input.equals(reversedString))
        {
            System.out.println("String is palindrome");
        }
        else
        {
            System.out.println("String is not palindrome");
        }
    }
}
