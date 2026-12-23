package TextPkg;

 interface abstractionInterface
{
    void printABI();
}

abstract class AbstractClass implements abstractionInterface
{
    abstract void printABC();
}

 class AbstractionDemoClass extends AbstractClass
{
    public void printABC()
    {
        System.out.println("Implemented AB method rom the Abstract class");
    }
    public void printABI()
    {
        System.out.println("Implemented interface in the Abstract class");
    }
}

public class AbstractionDemo{
    public static void main(String[] ar)
    {
        AbstractClass a=new AbstractionDemoClass();
        abstractionInterface i=new AbstractionDemoClass();
        a.printABC();
        i.printABI();
    }
}

