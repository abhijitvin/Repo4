package TextPkg;

interface CoffeeMachine
{
    void makeCoffee();

}

class AbstractionTest implements CoffeeMachine {

    public void makeCoffee()
    {
        boilWater();
        addCoffee();
        System.out.println("Making Coffee is not an easy task - but you have done it !!!");
    }

    private void boilWater()
    {
        System.out.println("Boil a water");
    }

    private void addCoffee(){
        System.out.println("Add the coffee");
    }

}

public class AbstractTest1
{
    public static void main(String[] args)
    {
        AbstractionTest ab=new AbstractionTest();
        ab.makeCoffee();
    }
}
