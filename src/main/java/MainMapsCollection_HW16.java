import java.util.*;

public class MainMapsCollection_HW16 {
    public static void main(String[] args){

        LinkedHashMap<String,Integer> lmap = new LinkedHashMap<>();

        lmap.put("Hamburg", 1900000);
        lmap.put("Munich", 1500000);
        lmap.put("Cologne", 1100000);
        lmap.put("Frankfurt", 770000);
        lmap.put("Stuttgart", 640000);
        lmap.put("Dusseldorf", 620000);
        lmap.put("Leipzig", 610000);
        lmap.put("Dortmund", 590000);
        lmap.put("Essen", 580000);

        System.out.println(lmap);

        int value = lmap.get("Leipzig");
        System.out.println(value);

        boolean res = lmap.containsKey("Dortmund");//проверяем есть ли такое название уже
        System.out.println(res);

        Set<String> keys = lmap.keySet();
        System.out.println(keys);

        lmap.remove("Essen");
        System.out.println(lmap);

        lmap.remove("Cologne",1100000);
        System.out.println(lmap);

        lmap.replace("Hamburg",2000000);
        System.out.println(lmap);

        lmap.replace("Frankfurt",770000,780000);
        System.out.println(lmap);

/////////////////////////////////////////////////////////////////

        HashMap<String,Integer> hmap = new HashMap<>();

        hmap.put("Hamburg", 1900000);
        hmap.put("Munich", 1500000);
        hmap.put("Cologne", 1100000);
        hmap.put("Frankfurt", 770000);
        hmap.put("Stuttgart", 640000);
        hmap.put("Dusseldorf", 620000);
        hmap.put("Leipzig", 610000);
        hmap.put("Dortmund", 590000);
        hmap.put("Essen", 580000);

        System.out.println(hmap);
        ////////////////////////////////////////////////

        TreeMap<String,Integer> tmap = new TreeMap<>();

        tmap.put("Hamburg", 1900000);
        tmap.put("Munich", 1500000);
        tmap.put("Cologne", 1100000);
        tmap.put("Frankfurt", 770000);
        tmap.put("Stuttgart", 640000);
        tmap.put("Dusseldorf", 620000);
        tmap.put("Leipzig", 610000);
        tmap.put("Dortmund", 590000);
        tmap.put("Essen", 580000);

        System.out.println(tmap);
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