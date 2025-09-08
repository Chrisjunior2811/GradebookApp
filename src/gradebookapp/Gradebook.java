package gradebookapp;

public class Gradebook {
    private final Student[] students;
    private int count;

    public Gradebook(int capacity) {
        students = new Student[capacity]; // ✅ Student, not Postgraduate
        count = 0;
    }

    Gradebook() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public void addStudent(Student s) {   // ✅ Student, not Postgraduate
        if (count < students.length) {
            students[count] = s;
            count++;
            System.out.println("Student added successfully!");
        } else {
            System.out.println("Gradebook is full!");
        }
    }

    public void printReport() {
        System.out.println("\n===== Gradebook Report =====");
        for (int i = 0; i < count; i++) {
            Student s = students[i];
            System.out.println("Name: " + s.getName());
            System.out.println("Average: " + s.getAverage());
            System.out.println("Highest: " + s.getHighest());
            System.out.println("Lowest: " + s.getLowest());
            System.out.println("----------------------------");
        }
    }

    public Student findTopStudent() {
        if (count == 0) return null;
        Student top = students[0];
        for (int i = 1; i < count; i++) {
            if (students[i].getAverage() > top.getAverage()) {
                top = students[i];
            }
        }
        return top;
    }

    public Student searchByName(String name) {
        for (int i = 0; i < count; i++) {
            if (students[i].getName().equalsIgnoreCase(name)) {
                return students[i];
            }
        }
        return null;
    }
}
