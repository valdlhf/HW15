import java.util.*;

public class MainMapsMethods {
    public static void main(String[] args){
        LinkedHashMap<String,Integer> lmap = new LinkedHashMap<>();
        lmap.put("Kiwi",50);
        lmap.put("Allpe",70);
        lmap.put("Grape",20);
        lmap.put("Orange",80);
        lmap.put("Banana",70);
        lmap.put("Kiwi",50);
        System.out.println(lmap);

        int value = lmap.get("Grape");
        System.out.println(value);

        boolean res = lmap.containsKey("Banana");//проверяем есть ли такое название уже
        System.out.println(res);

        Set<String> keys = lmap.keySet();
        System.out.println(keys);

        lmap.remove("Allpe");
        System.out.println(lmap);

        lmap.remove("Banana",70);
        System.out.println(lmap);

        lmap.replace("Grape",45);
        System.out.println(lmap);

        lmap.replace("Grape",45,67);
        System.out.println(lmap);

    }
}

/*
HOMEWORK
1. Create class MainMapsCollection
   HashMap, LinkedHashMap, TreeMap

   ["Berlin", "Tel-Aviv", "" ......... ]
           |           |
           3000000     5000000
printCitiesMap(Map<> map)

Berlin => 3000000
        .............

*/