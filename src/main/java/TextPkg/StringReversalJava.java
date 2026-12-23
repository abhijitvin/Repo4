package TextPkg;

public class StringReversalJava
{
    public static void main(String[] args) {
        String str="madam";
        String reversed="";

        for(int i=str.length()-1; i>=0; i--)
        {
            reversed += str.charAt(i);
        }

        if(reversed.equals(str))
        {
            System.out.println("String is Palindrome");
        }
        else
        {
            System.out.println("String is not Palindrome");

        }

        System.out.println(reversed);
    }
}
