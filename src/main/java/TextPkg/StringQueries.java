package TextPkg;

import java.sql.SQLOutput;
import java.util.Locale;

public class StringQueries {
    public static void main(String[] args) {
        String s="i love java";
        String regex="[A-Z]{3}[0-9]{1}";


        String srrr ="AVBC";


        System.out.println(srrr.matches("[0-9]+"));
        System.out.println(srrr.matches(regex));

        for(String str: s.split(" "))
        {
          //System.out.println(Character.toUpperCase(str.charAt(0))+" "+ str.substring(1)+" ");
           System.out.print((Character.toUpperCase(str.charAt(0)) + str.substring(1)+ " "));
        }
    }
}
