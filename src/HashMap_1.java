import java.util.*;

public class HashMap_1 {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("India", 120);
        map.put("US", 30);
        map.put("China", 150);
        map.put("China", 180);

        if (map.containsKey("ind")) {
            System.out.println("present");
        } else {
            System.out.println("absent");
        }

        System.out.println(map.containsValue(180));
        System.out.println(map.get("India"));
        System.out.println(map.get("japan"));

        for (Map.Entry<String, Integer> e : map.entrySet()) {
            System.out.print(e.getKey()+" ");
            System.out.print(e.getValue());
            System.out.println();
        }
        for (String k : map.keySet()) {
            System.out.println(k + " " + map.get(k));
        }

        map.remove("US");
        System.out.println(map);

    }
}
