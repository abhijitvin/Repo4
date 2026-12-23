package TextPkg;

import java.util.Arrays;
import java.util.Locale;

public class AnagramsStrings {
    public static void main(String[] args) {


        String s1 = "listen", s2 = "silent";

        char[] a = s1.toLowerCase().toCharArray();
        char[] b = s2.toLowerCase().toCharArray();



        Arrays.sort(a);
        Arrays.sort(b);

        if(Arrays.equals(a,b))
        {
            System.out.println("Strings are Anagrams:");
        }
        else {
            System.out.println("Are not Anagrams");
        }
    }

}
