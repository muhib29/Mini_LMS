public class Student {
    private String name;
    private String seatNo;
    private CourseList courseList;

    public Student(String name, String seatNo) {
        this.name = name;
        this.seatNo = seatNo;
        this.courseList = new CourseList(10); 
    }

    public Student(String name, String seatNo, CourseList courses) {
        this.name = name;
        this.seatNo = seatNo;
        this.courseList = courses;
    }
    public String getName(){
        return this.name;
    }
    public String getSeatNo(){
        return this.seatNo;
    }
    public CourseList getCourseList(){
        return this.courseList;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setSeatNo(String seatNo){
        this.seatNo = seatNo;
    }
    public boolean enrollCourse(Course course){
        return this.courseList.addCourse(course);
    }
    public boolean dropCourse(String code){   
        return this.courseList.removeCourse(code);
    }
    public String toString(){
        return this.name + " " + this.seatNo + " " + this.courseList.toString();
    }
}
