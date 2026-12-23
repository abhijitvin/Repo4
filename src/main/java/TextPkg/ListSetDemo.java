package TextPkg;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

import java.sql.Array;
import java.sql.SQLOutput;
import java.util.*;

public class ListSetDemo {

   public static int generateRandom(){
        int rnd=(int)(Math.random()*50);
        return rnd;
    }
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
//        Scanner input =new Scanner(System.in);
//        String s= input.nextLine();nextLine
        // Scanner in =new Scanner(System.in)
        int i = (int)(Math.random()*50);

        Random rnd = new Random();


        list.add("Abhijit");
        list.add("Abhijit");
        list.add("Vinchu");



//  set.add("Abhijit");
//  set.add("Abhijit");
//  set.add("Vinchu");

        Set<String> set=new HashSet<>(list);
        Map<String,Integer> map=new LinkedHashMap<>();
        Map<String, Integer> set1=new HashMap<>();

for(String s: set)
{
//    System.out.println(set);
    map.put(s,ListSetDemo.generateRandom());

}

        if(map.containsKey("Vinchu"))
        {
            System.out.println(map.get("Vinchu"));
        }
System.out.println(map);
    }
}


//List - allows duplicate values
//Set - allows unique values and order
//HashMap - stores the data in Key-val , order is not fixed
//LinkedHashMap = stores the data in Key-val , order is FCFI