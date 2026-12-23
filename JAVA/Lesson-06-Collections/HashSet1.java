import java.util.*;

public class HashSet1 {
    public static void main(String[] args){
        List<Integer> list = new ArrayList<>();

        list.add(10);
        list.add(23);
        list.add(13);
        list.add(66);
        list.add(13);
        list.add(10);
        list.add(56);

        System.out.println(list);
        
        Set<Integer> set = new HashSet<>();
        Set<Integer> treeSet = new LinkedHashSet<>();
        
        for(int i : list){
            set.add(i);
            treeSet.add(i);
        }
        
        System.out.println(set);
        System.out.println(treeSet);
        
        
    }
}
