package TextPkg;

class Animal
{
    public void RunTimeBindingTest()
    {
        System.out.println("Colour of Animal:");
    }

    public int compileTimeBindingTest(int a, int b)
    {
      int c = a+b;
      System.out.println(c );
      return c;
    }

    public int compileTimeBindingTest(int a, int b,int c)
    {
        int d = a+b+c;
        System.out.println(d );
        return d;
    }

}

class Cat extends Animal
{
    public void RunTimeBindingTest()
    {
        System.out.println("Cat's color is White");

    }
}

class Dog extends Animal
{
    public void RunTimeBindingTest()
    {
        System.out.println("Dog's color is Black");

    }

}

public class PolymorphismDemo extends Animal {
    public static void main(String[] ar)
    {

        Animal d=new Dog();
        d.RunTimeBindingTest();
        Animal ca=new Cat();
        ca.RunTimeBindingTest();
        Animal a =new Animal();
        a.compileTimeBindingTest(5,10);
        a.compileTimeBindingTest(2,5,7);

    }
}
