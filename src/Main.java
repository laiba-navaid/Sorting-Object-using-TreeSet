import java.util.Comparator;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

public class Main {
    public static void main(String[] args) {
        System.out.println("\n");
        System.out.println("Sorting using Comparable\n");

        Set<Student> mySet = new TreeSet<>();
        mySet.add(new Student(3,"Yousuf"));
        mySet.add(new Student(1,"Laiba"));
        mySet.add(new Student(2,"Aisha"));
        mySet.add(new Student(4,"Subhan"));

//        System.out.println("Students sorted by ID:");
//        Iterator<Student> it = mySet.iterator();
//        while(it.hasNext()) {
//            System.out.println(it.next());
//        }

        System.out.println("Students sorted by name:");
        Iterator<Student> it = mySet.iterator();
        while(it.hasNext()) {
            System.out.println(it.next());
        }

        // Using enhanced for loop (for-each):
//        System.out.println("Students sorted by name:");
//        for (Student s : mySet) {
//            System.out.println(s);
//        }

        System.out.println("\n");
        System.out.println("Sorting using Comparator (Lambda expression)\n");

        // Comparator for normal order: first by name, then by seatNo
        Comparator<Student> byNameThenSeatNo = (s1, s2) -> {
            int nameCompare = s1.getName().compareTo(s2.getName()); // compare names (A → Z)
            if(nameCompare != 0) {
                return nameCompare;  // if names are different, use name result
            } else {
                return s1.getSeatNo() - s2.getSeatNo(); // if names are same, sort by SeatNo (small → large)
            }
        } ;
        Set<Student> students = new TreeSet<>(byNameThenSeatNo);
//        Set<Student> students = new TreeSet<>((s1, s2) -> s2.getSeatNo() - s1.getSeatNo());
//        Set<Student> students = new TreeSet<>((s1, s2) -> s2.getName().compareTo(s1.getName()));
        students.add(new Student(3,"Yousuf"));
        students.add(new Student(1,"Laiba"));
        students.add(new Student(2,"Aisha"));
        students.add(new Student(4,"Aisha"));

//        System.out.println("Students sorted in reverse order by ID:");
//        Iterator<Student> it2 = students.iterator();
//        while(it2.hasNext()) {
//            System.out.println(it2.next());
//        }

        System.out.println("Students sorted in reverse order by name:");
        Iterator<Student> it2 = students.iterator();
        while(it2.hasNext()) {
            System.out.println(it2.next());
        }

    }
}
