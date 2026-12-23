import java.util.*;

public class CustomSorting {

    static class Student {
        String name;
        int age;
        int marks;

        Student(String name, int age, int marks) {
            this.name = name;
            this.age = age;
            this.marks = marks;
        }

    }

    public static void main(String[] arg) {

        List<Student> list = new ArrayList<>();

        list.add(new Student("Utkarsh", 22, 90));
        list.add(new Student("Mantu", 23, 92));
        list.add(new Student("Ansh", 24, 92));
        list.add(new Student("Anand", 23, 97));
        list.add(new Student("Gaurav", 27, 95));
        list.add(new Student("Anurag", 21, 99));

        // System.out.println(list);
        for (Student s : list) {
            System.out.println(s.name + "--->" + s.age + "--->" + s.marks);
        }

        // list.sort(
        // (a, b) -> Integer.compare(b.marks, a.marks));

        list.sort(
                Comparator.comparingInt((Student s) -> s.marks).reversed()
                        .thenComparing(Comparator.comparingInt((Student s) -> s.age).reversed())
                        .thenComparing(s -> s.name)
                );
        System.out.println("After Comparator: ");
        for (Student s : list) {
            System.out.println(s.name + "--->" + s.age + "--->" + s.marks);
        }
    }
}
