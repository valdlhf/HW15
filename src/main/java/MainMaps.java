import java.util.*;

public class MainMaps {
    public static void main(String[] args){
        HashMap<String,Integer> hmap = new HashMap<>();
        hmap.put("Kiwi",50);
        hmap.put("Allpe",70);
        hmap.put("Grape",20);
        hmap.put("Orange",80);
        hmap.put("Banana",70);
        hmap.put("Kiwi",50);
        System.out.println(hmap);

        LinkedHashMap<String,Integer> lmap = new LinkedHashMap<>();
        lmap.put("Kiwi",50);
        lmap.put("Allpe",70);
        lmap.put("Grape",20);
        lmap.put("Orange",80);
        lmap.put("Banana",70);
        lmap.put("Kiwi",50);
        System.out.println(lmap);


        TreeMap<String,Integer> tmap = new TreeMap<>();
        tmap.put("Kiwi",50);
        tmap.put("Allpe",70);
        tmap.put("Grape",20);
        tmap.put("Orange",80);
        tmap.put("Banana",70);
        tmap.put("Kiwi",50);
        System.out.println(tmap);

        printMap(hmap);
        printMap(lmap);
        printMap(tmap);

    }

    private static void printMap(Map<String, Integer> map) {// у мепа нет индексов пожтому мы не можем использовать цинл for
        //поэтому нам нужна следубщая строка
        Set<String> set = map.keySet();//получает ключь возвращает значение
        for (String key : set){
            System.out.print(key + " : ");
            int value = map.get(key);
            System.out.println(value);
        }
        System.out.println("                  ");
        System.out.println("**********************************************************");
        System.out.println("                  ");
    }

}
/*
                Iterable
                    |
               Collection
        |                        |
       List                     Set
|              |           |          |
ArrayList    LinkedList  HashSet     TreeSet
                           |
                      LinkedHashSet

-------------------------------------------------------------------------------------------

              Map // у мэпа нет индекса но есть пара(как тут название(ключ keys) и сколько(значение values))
         |            |
   HashMap          TreeMap
       |
 LinkedHashMap
        keys==================================//они должгы быть уникальными
set ["kiwi", "apple", "grape", "orange", "banana"]    <-map
       |         |       |         |          |
      50        70      20        80         70
      values=====================================//могут повторяться тк они привызяны к ключам

 */