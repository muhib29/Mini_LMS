import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
      
        Scanner scanner = new Scanner(System.in);
        StudentList studentList = new StudentList();

        boolean running = true;
        while (running) {
            System.out.println("==== Mini-LMS ====");
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Search Student");
            System.out.println("4. Sort Students");
            System.out.println("5. Enroll Course for Student");
            System.out.println("6. Drop Course for Student");
            System.out.println("7. Search Course for Student");
            System.out.println("8. Sort Courses for Student");
            System.out.println("9. Show All Students");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            int choice = readInt(scanner);
            if (choice != 1 && choice != 0 && studentList.isEmpty()) {
                System.out.println("Please add at least one student first (option 1).");
                System.out.println();
                continue;
            }
            switch (choice) {
                case 1: {
                    System.out.print("Enter Student Name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter Student Seat No: ");
                    String seatNo = scanner.nextLine();
                    boolean added = studentList.addStudent(new Student(name, seatNo));
                    System.out.println(added ? "Student added." : "Failed to add student.");
                    break;
                }
                case 2: {
                    System.out.print("Enter Seat No to remove: ");
                    String seatNo = scanner.nextLine();
                    boolean removed = studentList.removeStudent(seatNo);
                    System.out.println(removed ? "Student removed." : "Student not found.");
                    break;
                }
                case 3: {
                    System.out.println("Search by: 1) Name  2) Seat No");
                    int sub = readInt(scanner);
                    Student s = null;
                    if (sub == 1) {
                        System.out.print("Enter Name: ");
                        s = studentList.searchByName(scanner.nextLine());
                    } else {
                        System.out.print("Enter Seat No: ");
                        s = studentList.searchBySeatNo(scanner.nextLine());
                    }
                    System.out.println(s != null ? s.toString() : "Student not found.");
                    break;
                }
                case 4: {
                    System.out.println("Sort by: 1) Name  2) Seat No");
                    int sub = readInt(scanner);
                    if (sub == 1) studentList.sortByName(); else studentList.sortBySeatNo();
                    System.out.println("Students sorted.");
                    break;
                }
                case 5: { // Enroll course
                    Student s = askStudentBySeat(scanner, studentList);
                    if (s == null) break;
                    System.out.print("Enter Course Name: ");
                    String cname = scanner.nextLine();
                    System.out.print("Enter Course Code: ");
                    String ccode = scanner.nextLine();
                    boolean ok = s.enrollCourse(new Course(cname, ccode));
                    System.out.println(ok ? "Course enrolled." : "Could not enroll (list full?).");
                    break;
                }
                case 6: { // Drop course
                    Student s = askStudentBySeat(scanner, studentList);
                    if (s == null) break;
                    System.out.print("Enter Course Code to drop: ");
                    String ccode = scanner.nextLine();
                    boolean ok = s.dropCourse(ccode);
                    System.out.println(ok ? "Course dropped." : "Course not found.");
                    break;
                }
                case 7: { // Search course for student
                    Student s = askStudentBySeat(scanner, studentList);
                    if (s == null) break;
                    System.out.println("Search by: 1) Name  2) Code");
                    int sub = readInt(scanner);
                    Course found;
                    if (sub == 1) {
                        System.out.print("Enter Course Name: ");
                        found = s.getCourseList().searchByName(scanner.nextLine());
                    } else {
                        System.out.print("Enter Course Code: ");
                        found = s.getCourseList().searchByCode(scanner.nextLine());
                    }
                    System.out.println(found != null ? found.toString() : "Course not found.");
                    break;
                }
                case 8: { // Sort courses for student
                    Student s = askStudentBySeat(scanner, studentList);
                    if (s == null) break;
                    System.out.println("Sort by: 1) Name  2) Code");
                    int sub = readInt(scanner);
                    if (sub == 1) s.getCourseList().sortByName(); else s.getCourseList().sortByCode();
                    System.out.println("Courses sorted.\n" + s.getCourseList().toString());
                    break;
                }
                case 9: {
                    System.out.println(studentList.toString());
                    break;
                }
                case 0: {
                    running = false;
                    break;
                }
                default:
                    System.out.println("Invalid choice.");
            }
            System.out.println();
        }
        scanner.close();
        System.out.println("Goodbye.");
    }

    private static int readInt(Scanner scanner) {
        while (true) {
            String line = scanner.nextLine();
            try {
                return Integer.parseInt(line.trim());
            } catch (NumberFormatException e) {
                System.out.print("Enter a valid number: ");
            }
        }
    }

    private static Student askStudentBySeat(Scanner scanner, StudentList studentList) {
        System.out.print("Enter Student Seat No: ");
        String seatNo = scanner.nextLine();
        Student s = studentList.searchBySeatNo(seatNo);
        if (s == null) {
            System.out.println("Student not found.");
        }
        return s;
    }
}
