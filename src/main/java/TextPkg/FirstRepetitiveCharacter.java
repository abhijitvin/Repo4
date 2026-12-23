package TextPkg;

import java.util.HashMap;
import java.util.Map;

public class FirstRepetitiveCharacter {
    public static void main(String[] args) {
        String s = "interviewer";
       // StringBuilder sb=new StringBuilder(s);
      //  sb.reverse();
        Map<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < s.length(); i++)
        {
            char c = s.charAt(i);
            if (s.indexOf(c) == s.lastIndexOf(c))
            {
                System.out.println("First Non-repetitive character is : " +c);
                break;
//                if (map.containsKey(c))
//                {
//                    map.put(c, map.get(c) + 1);
//                }
//                else
//                {
//                    map.put(c, 1);
//                }
            }
        }
       // System.out.println(map);
    }
}
//         Char c=s.charAt(i);
//           if(s.indexOf(c) !=s.lastIndexOf(c))
//            {
//                System.out.println(c);
//                break;
//            }






