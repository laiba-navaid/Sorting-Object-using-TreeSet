public class Student implements Comparable<Student> {
    private String name;
    private int seatNo;

    public Student(int seatNo, String name) {
        this.seatNo = seatNo;
        this.name = name;
    }

    public int getSeatNo() {
        return seatNo;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return seatNo + " - " + name;
    }

    // This method tells TreeSet how to compare two Student objects
    @Override
    public int compareTo(Student other) {
        // Sort students by ID (ascending order)
        // return this.seatNo - other.seatNo;
        // OR to sort students by name (ascending order):
        return this.name.compareTo(other.name);
    }

}