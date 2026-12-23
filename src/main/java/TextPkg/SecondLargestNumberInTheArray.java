package TextPkg;

import java.util.Arrays;

public class SecondLargestNumberInTheArray {
    public static void main(String[] args) {
        int[] array={1,5,7,19,17,11};
      //  Arrays.sort(array);
        int max=array[0];

        for(int num:array)
        {
            if(num>max)
            {
               // array[0]=num;
                max=num;
            }
        }
        System.out.println("Largest number is : "+max);

        Arrays.sort(array);
        for(int i=array.length-1;i>=0;i--)
        {
            if(array[i] !=array[i-1])
            {
                System.out.println("Second Highest number is :" +array[i-1]);
                break;
            }
        }
    }
}
