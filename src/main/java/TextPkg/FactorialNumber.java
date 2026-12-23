package TextPkg;

public class FactorialNumber {
    public static void main(String[] args) {
        int n=7;
        int fact=1;

        for(int i=1;i<=n;i++)
        {
            fact *=i;
            //fact =fact*i;
        }
        System.out.println();
    }
}
