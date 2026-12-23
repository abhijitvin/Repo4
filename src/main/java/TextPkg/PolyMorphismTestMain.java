package TextPkg;

class AnimalTest
{
    private String animalColor="Blue";

        public void setAnimalColor(String col) {
        animalColor=col;
        }

    public String getAnimalColor() {
        System.out.println("Animal's colour is :" +animalColor);
       return animalColor;

    }

    public void animalSize()
    {
        System.out.println("Animals have so many sizes :");
    }
}

class DogTest extends AnimalTest
{
    public void setAnimalColor(String col) {
        super.setAnimalColor(col);
    }
    public String getAnimalColor(String col) {
        return super.getAnimalColor();
    }

}




public class PolyMorphismTestMain {
    public static void main(String[] args) {
        AnimalTest at=new DogTest();
       at.setAnimalColor("Green");
              at.getAnimalColor();

       // AnimalTest at=new DogTest();
        at.setAnimalColor("yellow");
        at.getAnimalColor();

    }
}
