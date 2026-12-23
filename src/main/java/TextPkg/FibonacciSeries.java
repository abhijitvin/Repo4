package TextPkg;

public class FibonacciSeries {
    //0 1 1 2 3 5 8 13 21 34
    public static void main(String[] args) {

        int a=0, b=1;
        for(int i=0; i<20;i++)
        {
            int next=a+b;
            System.out.println(a+" "+b+" ");
            a=b;
            b=next;
        }

//        int a=0, b=1;
//       // System.out.print(a+ " " +b +" ");
//        for(int i=0; i<10;i++)
//        {
//
//            int next=a+b;
//            System.out.print(a+" ");
//            a=b;
//            b=next;
//        }
    }
}
// a, b next , next =a+b, a=b, b=next