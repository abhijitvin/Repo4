package TextPkg;

import java.util.HashMap;
import java.util.Map;

import static TextPkg.ListSetDemo.generateRandom;

abstract class ABString
{
    String str;
    ABString(String s)
    {
       this.str=s;
    }
    abstract void reverseString(String str);

}

public class ReverseWordsInTheString extends ABString
{
String in;
    ReverseWordsInTheString(String s){
        super(s);
    }
    public static int generateRandom(){
        int rnd=(int)(Math.random()*50);
        return rnd;
    }

    public void reverseString(String input)
    {
        Map<String,Integer> map=new HashMap<>();
        int rand=(int)(Math.random()*100);

        for(String tobeReversed:input.split(" "))
        {
//            if(map.containsKey(tobeReversed)) {
//                map.put(tobeReversed, map.get(tobeReversed)+1 );
//            }
//            else
//            {
//                map.put(tobeReversed,generateRandom());
//            }
            String revStr = new StringBuilder(tobeReversed).reverse() + " ";
           // String revStr += /new StringBuilder(tobeReversed).reverse() +" ";
           System.out.print(revStr);
        }


    }

    public static void main(String[] args) {
        String input = "I love Java";
        ReverseWordsInTheString  rev=new ReverseWordsInTheString(input);
        rev.reverseString(input);
    }


}
