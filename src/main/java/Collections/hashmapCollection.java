package Collections;


import java.util.HashMap;
import java.util.Map;

public class hashmapCollection {

    public static void main(String arg[]) {
        //Students Score
        HashMap<String, Integer> map = new HashMap<String, Integer>();
        map.put("vishal", 10);
        map.put("sachin", 30);
        map.put("vaibhav", 20);

        System.out.println("Size of Hashmap:  "+map.size());

        for(Map.Entry<String,Integer> e: map.entrySet()) {
            System.out.println("Key: "+ e.getKey() + " Value: "+e.getValue());
        }

    }
}
