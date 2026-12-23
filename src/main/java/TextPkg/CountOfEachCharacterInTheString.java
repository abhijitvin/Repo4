package TextPkg;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class CountOfEachCharacterInTheString {
    public static void main(String[] args) {
        String s="interviewer";

       Map<Character,Integer> map=new LinkedHashMap<>();
       for(int i=0;i<s.length();i++)
       {
           char c =s.charAt(i);
           if(map.containsKey(c))
           {
               map.put(c,map.get(c)+1);

           }
           else{
               map.put(c,1);
           }
       }
       for(char key: map.keySet())
       {
        System.out.println(key +" count :" +map.get(key));
       }
    }
}
