package TextPkg;

import java.util.HashMap;
import java.util.Map;

public class RemoveDuplicatesFromArray {
    public static void main(String[] args) {
        int[] array={1,3,2,5,5,2};
        Map<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<array.length-1;i++)
        {
            if(map.containsKey(array[i]))
            {
                map.remove(array[i],map.get(i));
            }
            else
            {
                map.put(array[i],1);
            }
        }
//Find Min Max from Array
        int min= array[0];
        int max= array[0];
        for(int num:array)
        {
            if(num<min)
            {
                min=num;
            }
            if(num>max)
            {
                max=num;
            }
        }
        System.out.println("Min number is :"+min);
        System.out.println("Max number is :"+max);

        System.out.println(map);
    }
}
