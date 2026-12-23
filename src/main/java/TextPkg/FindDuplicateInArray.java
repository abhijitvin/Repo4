package TextPkg;

import java.lang.reflect.Array;
import java.util.Arrays;

public class FindDuplicateInArray {
    public static void main(String[] args) {
        int[] array={1,3,3,5,6,6};
        Arrays.sort(array);
        int a=0;
        for(int i=0;i<array.length-1;i++)
        {
            if(array[i]==array[i+1])
            {
                System.out.println(array[i]);
            }

        }
    }
}
