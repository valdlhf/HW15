import java.util.*;

public class MainStringMap {
    public static void main(String[] args){
        printCharsValues("caabbcaabbc");
        printWordsRevers("hello any hello bye hello bye bye any");
    }


    public static void printWordsRevers(String s){
        ComparatorStringReverse comp = new ComparatorStringReverse();// для варината 1 эта строчка и еще один класс не нужем
      TreeMap<String,Integer> map = new TreeMap<>(comp);// для варината 1 пустые скобки оставляем
      String[] ar = s.split(" ");
      for (String str : ar){
          if (map.containsKey(str) == false){
              map.put(str,1);
          }
          else {
              int value =map.get(str);
              value++;
              map.replace(str,value);
          }
      }
      ///////////////////
        //Set<String> keys = map.descendingKeySet();// для варината 1 эта строчка не нужна
        Set<String> keys = map.keySet();// для варината 2 эта строчка  не нужна
      for (String key : keys){
          System.out.print(key + " = ");
          int value = map.get(key);
          System.out.println(value);
      }
    }

    /*
s-> "hello any hello bye hello bye bye any"
       0.     1.   2.   3.     4.    5.   6.   7
ar->[hello][any][hello][bye][hello][bye][bye][any]

hello = 3
bye = 3
any = 2
 */

    public static void printCharsValues(String s){
        TreeMap<Character,Integer> map = new TreeMap<>();
        //////////////////////// filling map
        for (int i = 0; i<s.length(); i++){
            char sym = s.charAt(i);
            if (map.containsKey(sym) == false){
                map.put(sym,1);
            }
            else {
                int value = map.get(sym);
                value++;
                map.replace(sym,value);
            }
        }
        ///////////////////////// printing map
        Set<Character> keys = map.keySet();
        for (char key : keys){
            System.out.print(key + "->");
            int value = map.get(key);
            System.out.println(value);
        }
    }
}
/*
        Classwork(INTERVIEW)
public static void printCharsValues(String s)
s-> "caabbcaabbc"
to print by abc(use map):
"caabbcaabbc"
a->4
b->4
c->3
 */


/*
"hello any hello bye hello bye bye any"
 */