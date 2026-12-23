package TextPkg;

import java.util.HashMap;
import java.util.Map;

public class CNT {

    public static void main(String[] args) {
        String str="Interviewer";

        Map<Character, Integer> map=new HashMap<>();

        int count =0;
        for(int i=0;i<str.length();i++)
        {
            char c=Character.toUpperCase(str.charAt(i));
            if(map.containsKey(c))
            {
                //count++;
                map.put(c,map.get(c)+1);
            }
            else
            {
                map.put(c,1);
            }
        }

        System.out.println(map);
    }
}
