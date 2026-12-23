package Tester;

import java.util.ArrayList;
import java.util.List;

class Item
{
    private  String desc;
    List<String> list=new ArrayList();
    public String getDescription()
    {
        return desc;
    }

    public void setDescription(String description)
    {
        //desc.toUpperCase();
        this.desc=description;
        list.add(description);

    }
    public String makeCapital(String s)
    {
        return s.toUpperCase();
    }

    public void modifyDesc(Item item, String desc)
    {
      // item=new Item();
        item.setDescription(desc);
        list.add(desc);

    }

    public static void main(String[] args)
    {
        Item it1=new Item();
        it1.setDescription("Red");

        it1.modifyDesc(it1,"Bluee");

        Item it2=new Item();
        it2.setDescription("Mango");
        ////it2.setDescription("Red");



        System.out.println(it1.getDescription());
        System.out.println(it2.getDescription());

        System.out.println(it1.list);
    }
}