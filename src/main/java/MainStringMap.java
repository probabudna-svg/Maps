import java.util.Set;
import java.util.TreeMap;

public class MainStringMap {
    public static void main(String[] args) {
        printCharsValues("caabbcaabbc");
        printWordsReverse("hello any hello bye hello bye bye any");
    }
    public static void printWordsReverse(String s){
        ComparatorStringReverse comp  = new ComparatorStringReverse();
        TreeMap<String,Integer> map = new TreeMap<>(comp);
        String[] ar = s.split(" ");
        for (String str : ar){
            if(map.containsKey(str) == false){
                map.put(str,1);
            }
            else {
                int value = map.get(str);
                value++;
                map.replace(str,value);
            }
        }
        //////////////////////////////////////////
        //Set<String> keys =  map.descendingKeySet();
        Set<String> keys = map.keySet();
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
            str
                  map
              key  |  value
              any      2
              bye.     3
              hello    3
        keys->[hello, bye, any]
                           key

        hello = 3
        bye = 3
        any = 2



         */



    public static void printCharsValues(String s){
        TreeMap<Character,Integer> map =
                new TreeMap<>();
        /// ///////////filling map
        for (int i = 0; i< s.length();i++){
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
        /////////////printing map
        Set<Character> keys = map.keySet();
        for (char key : keys){
            System.out.print(key + "->");
            int value = map.get(key);
            System.out.println(value);
        }
    }
}
 /*
        public static void printCharsValues(String s)
               i++
     012345678910
s-> "caabbcaabbc"
to print by abc(use map):
               map
            key  value
           ------------
           a        4
           b        4
           c        3
        keys-> [a, b, c]

"caabbcaabbc"
a->4
b->4
c->3




         */
