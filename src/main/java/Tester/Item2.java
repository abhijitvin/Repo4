package Tester;



public class Item2
{
    private String desc;
    public String getDescription()
    {
        return desc;
    }

    public void setDescription(String desc)
    {

        this.desc = desc;
    }

    public static void modifyDesc(Item item, String desc)
    {
        //item = new Item();
        item.setDescription(desc);
    }

    public static void main(String [] args) {
        Item it = new Item();
        it.setDescription("Blue");
      //  it.getDescription();

        Item it2 = new Item();
        it2.setDescription("RED");
        //it2.getDescription();

        modifyDesc(it,"Green");
        // System.out.println();
        System.out.println(it.getDescription());
        System.out.println(it2.getDescription());
    }
}