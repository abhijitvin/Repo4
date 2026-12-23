package TextPkg;

import java.util.HashSet;
import java.util.Locale;
import java.util.Scanner;
import java.util.Set;

public class ReverseWordsInSentence {
    public static void main(String[] args) {

        String s="I love Java";
        String result="";

        for (String rev: s.split(" "))
        {
            result += new StringBuilder(rev).reverse() + " ";
        }
        System.out.println(result);
      //  result+= new StringBuilder(s).reverse();
    //  result += new StringBuilder(s).reverse();
        //  System.out.println(rev);

//        for(String str:s.split(" "))
//        {
//            result += new StringBuilder(str).reverse()+" ";
//        }

       // System.out.println(result);

//        for(String str:s.split(" "))
//      {
//     //   result+= new StringBuilder(str).reverse()+" ";
//
//         // System.out.println(Character.toUpperCase(c));
//
//     }

//        for(int i=s.length()-1;i>=0;i--){
//            char c=s.charAt(i);
//            result +=c;
//        }
//
//      System.out.println(result.trim());
    }
}