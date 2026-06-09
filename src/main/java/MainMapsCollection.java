import java.util.*;


public class MainMapsCollection {
    public static void main(String[] args) {

        HashMap<String, Integer> hmap = new HashMap<>();
        hmap.put("Berlin", 3000000);
        hmap.put("Hamburg", 1900000);
        hmap.put("Munich", 1500000);
        hmap.put("Cologne", 1100000);
        hmap.put("Frankfurt", 760000);

        LinkedHashMap<String, Integer> lmap = new LinkedHashMap<>();
        lmap.put("Berlin", 3000000);
        lmap.put("Hamburg", 1900000);
        lmap.put("Munich", 1500000);
        lmap.put("Cologne", 1100000);
        lmap.put("Frankfurt", 760000);

        TreeMap<String, Integer> tmap = new TreeMap<>();
        tmap.put("Berlin", 3000000);
        tmap.put("Hamburg", 1900000);
        tmap.put("Munich", 1500000);
        tmap.put("Cologne", 1100000);
        tmap.put("Frankfurt", 760000);

        System.out.println("HashMap: ");
        printCitiesMap(hmap);
        System.out.println("LinkedHashMap: ");
        printCitiesMap(lmap);
        System.out.println("TreeMap: ");
        printCitiesMap(tmap);

    }

    private static void printCitiesMap(Map<String, Integer> map) {
        Set<String> set = map.keySet();
        for (String key : set){
            System.out.print(key + " => ");
            int value = map.get(key);
            System.out.println(value);
        }
        System.out.println("******************************");

    }


}


//HOMEWORK
//1. Create class MainMapsCollection
//   HashMap, LinkedHashMap, TreeMap
//
//   ["Berlin", "Tel-Aviv", "" ......... ]
//           |           |
//           3000000     5000000
//printCitiesMap(Map<> map)
//
//Berlin => 3000000