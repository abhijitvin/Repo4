package TextPkg;

import java.util.HashMap;
import java.util.Map;

interface Vehicle
{
    void applyBreak();
    void speedUp();
    public static final int a=1;
}

interface Payment
{
 void pay(int a);
}

abstract class Shape
{
    String s;
    Shape(String str)
    {
     this.s=str;
    }

   abstract void area();

   void getArea()
   {
       System.out.println("");
   }

}
public class RemoveDuplicateCharacters  {





    public static void main(String[] args) {
        String str="interviewer";
        Map<Character,Integer> map= new HashMap<>();

        //Payment p=new RemoveDuplicateCharacters();
        //p.pay(100);

        for(int i=0;i<str.length();i++)
        {
            char c=str.charAt(i);
            if(map.containsKey(c))
            {
                map.put(c,map.get(c)+1);
                //map.remove(c);
            }
            else
            {
                map.put(c,1);
            }
        }
        System.out.println(map);
    }
}
