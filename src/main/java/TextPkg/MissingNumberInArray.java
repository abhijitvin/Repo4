package TextPkg;

public class MissingNumberInArray {
    public static void main(String[] args) {
        int[] numbers={1,2,4,5,6,7,8};
        int n=numbers.length+1;

        int expectedSum= n*(n+1)/2;
        System.out.println("Expected Sum :"+expectedSum );
        int actualSum=0;

        for(int num:numbers)
        {
            actualSum +=num;
        }

    //    System.out.println("Actual Sum is :" +actualSum);

        System.out.println("Missing number is :" +(expectedSum-actualSum));

    }
}
