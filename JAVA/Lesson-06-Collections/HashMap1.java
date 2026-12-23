import java.util.*;

public class HashMap1 {
    public static void main(String[] args){
        List<Integer> list = new ArrayList<>();

        list.add(10);
        list.add(23);
        list.add(13);
        list.add(66);
        list.add(13);
        list.add(10);
        list.add(56);
        list.add(10);

        System.out.println(list);
        
        Map<Integer, Integer> freq = new HashMap<>();

        for(int i : list){
            freq.put(i, freq.getOrDefault(i, 0) + 1);
        }

        for(int key : freq.keySet()){
            System.out.println(key + "-->" + freq.get(key));
        }
        
    }
    
}
