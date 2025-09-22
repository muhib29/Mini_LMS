import java.util.ArrayList;
import java.util.List;

public class StudentList {
    // students: ArrayList <Student>
    private ArrayList<Student> students;

    public StudentList() {
        this.students = new ArrayList<>();
    }

    public boolean addStudent(Student student) {
        return this.students.add(student);
    }

    public boolean removeStudent(String seatNo) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getSeatNo().equals(seatNo)) {
                students.remove(i);
                return true;
            }
        }
        return false;
    }
    public Student searchByName(String name) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getName().equals(name)) {
                return students.get(i);
            }
        }
        return null;
    }
    public Student searchBySeatNo(String seatNo) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getSeatNo().equals(seatNo)) {
                return students.get(i);
            }
        }
        return null;
    }
    public void sortByName() {
        for (int i = 0; i < students.size(); i++) {
            for (int j = i + 1; j < students.size(); j++) {
                if (students.get(i).getName().compareTo(students.get(j).getName()) > 0) {
                    Student temp = students.get(i);
                    students.set(i, students.get(j));
                    students.set(j, temp);
                }
            }
        }
    }
    public void sortBySeatNo() {
        for (int i = 0; i < students.size(); i++) {
            for (int j = i + 1; j < students.size(); j++) {
                if (students.get(i).getSeatNo().compareTo(students.get(j).getSeatNo()) > 0) {
                    Student temp = students.get(i);
                    students.set(i, students.get(j));
                    students.set(j, temp);
                }
            }
        }
    }
    public String toString() {
        return this.students.toString();
    }

    public boolean isEmpty() {
        return this.students.isEmpty();
    }

    public int size() {
        return this.students.size();
    }

    public List<Student> getAll() {
        return new ArrayList<>(this.students);
    }
}
