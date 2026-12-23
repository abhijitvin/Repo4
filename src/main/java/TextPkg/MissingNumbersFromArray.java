package TextPkg;

import java.util.Arrays;

public class MissingNumbersFromArray {
    public static void main(String[] args) {
        {
            String s1=new String("S1");
            String s2=new String("S1");
            //Integer a=new Integer(129);
            Integer x = 127, y = 127;  System.out.println(x == y); // true
            Integer p = 128, q = 128;  System.out.println(p == q); // fals

            if(s1==s2)
            {
                System.out.println("true");
            }
            else
            {
                System.out.println("false");
            }

            int[] numbers = {1, 2, 3, 5,6, 7, 8};
            int n = numbers.length + 1;

            int expected_sum = n * (n + 1) / 2;
            int actual_sum = 0;

            for (int num : numbers) {
                actual_sum += num;
            }
            System.out.println("Missing Number is :" + (expected_sum - actual_sum));

        }

    }
}
