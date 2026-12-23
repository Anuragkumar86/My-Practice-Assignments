import java.util.*;

public class ArrayList1 {
    public static void main(String[] args){
        List<Integer> list = new ArrayList<>();

        list.add(10);
        list.add(23);
        list.add(3);
        list.add(66);
        list.add(13);
        list.add(5);
        list.add(56);

        System.out.println(list);
        
        list.remove(2);
        System.out.println(list);
        
        list.remove(Integer.valueOf(13));
        System.out.println(list);
        
        list.set(2, 10000);
        System.out.println(list);
        
        System.out.println(list.contains(5));
        
        Collections.sort(list);
        System.out.println(list);
        
        Collections.reverse(list);
        System.out.println(list);

        for(int i : list){
            System.out.print(i + " -> ");
        }
        
    }
}
