package TextPkg;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class DuplicateNumberInTheArray {
    public static void main(String[] args) {
        int[] array={1,7,3,5,3};
        Arrays.sort(array);
        Map<Integer,Integer> map=new HashMap<>();

        //  Loop to find the second highest number
        for(int i=array.length-1;i>=0;i--)
        {
            if(array[i]!=array[i-1])
            {
                System.out.println("Second Highest Number is :"+array[i-1]);
                break;
            }
        }

      //  Loop to find the duplicate number

        for(int i=0;i<array.length;i++)
        {
            int num=array[i];
            if(map.containsKey(num))
            {
                map.put(num, map.get(num)+1);
                System.out.println("Duplicate number is : "+ num);
                //break;
            }
             else
            {
                map.put(num,1);
            }
        }
        System.out.println(map);
    }
}
