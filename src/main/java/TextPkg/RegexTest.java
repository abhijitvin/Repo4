package TextPkg;

import java.util.Scanner;

public class RegexTest { //ANPPV5666B

    public static void main(String[] args) {
        String regex ="[A-Z]{3}[ABCFGHLJPT][A-Z][0-9]{4}[A-Z]";
        //String regex="[A-Z]{5}[0-9]{4}[A-Z]";
        System.out.println("Enter Pan number :");
        String regex2= "[A-Z]{5}[0-9]{4}";
        Scanner scanner=new Scanner(System.in);
        String input=scanner.nextLine();
        String in= input.trim().toUpperCase();
        System.out.println(in);

        String pan1="aNPPV5666B";
        String pan2="AN3NNNNBI8";

       pan1= pan1.trim().toUpperCase();//toUpperCase();System.out.println(pan1);
       pan2= pan2.trim().toUpperCase();

       Boolean b =in.matches(regex);
        Boolean b2=in.matches(regex);
        System.out.println(b);

        b=pan2.matches(regex);
        System.out.println(b);
    }

}














//public static void main(String[] args) {
//    String regex="^[A-Z]{3} [ABCFGHLJPT][A-Z] [0-9]{4}[A-Z]$";
//    String input1="ANPPV5666B";
//    String input2="ANPPV5666B";
//
//    System.out.println(input1.matches(regex));
//    System.out.println(input2.matches(regex));
//}