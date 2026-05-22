import java.util.*;

class Student<T> {
    T id;
    String name;

    Student(T id, String name) {
        this.id = id;
        this.name = name;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
    }
}

public class StudentManagement {
    public static void main(String[] args) {

        ArrayList<Student<Integer>> list = new ArrayList<>();

        list.add(new Student<>(101, "Vaish"));
        list.add(new Student<>(102, "Rahul"));
        list.add(new Student<>(103, "Priya"));

        Iterator<Student<Integer>> itr = list.iterator();

        while(itr.hasNext()) {
            Student<Integer> s = itr.next();

            s.display();
            System.out.println();
        }
    }
}