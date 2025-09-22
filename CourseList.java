public class CourseList {
    private Course[] courses;
    private int size;
    private int count;

    public CourseList(int size) {
        this.size = size;
        this.courses = new Course[size];
        this.count = 0;
    }

    public boolean addCourse(Course course) {
        if (course == null) {
            return false;
        }
        if (count < size) {
            courses[count] = course;
            count++;
            return true;
        }
        return false;
    }

    public boolean removeCourse(String code) {
        for (int i = 0; i < count; i++) {
            if (courses[i] != null && courses[i].getCode().equals(code)) {
                for (int j = i; j < count - 1; j++) {
                    courses[j] = courses[j + 1];
                }
                courses[count - 1] = null;
                count--;
                return true;
            }
        }
        return false;
    }
    public Course searchByName(String name) {
        for (int i = 0; i < count; i++) {
            if (courses[i] != null && courses[i].getName().equals(name)) {
                return courses[i];
            }
        }
        return null;
    }

    public Course searchByCode(String code) {
        for (int i = 0; i < count; i++) {
            if (courses[i] != null && courses[i].getCode().equals(code)) {
                return courses[i];
            }
        }
        return null;
    }
    
    public void sortByName() {
        for (int i = 0; i < count; i++) {
            for (int j = i + 1; j < count; j++) {
                if (courses[i].getName().compareTo(courses[j].getName()) > 0) {
                    Course temp = courses[i];
                    courses[i] = courses[j];
                    courses[j] = temp;
                }
            }
        }
    }

    public void sortByCode() {
        for (int i = 0; i < count; i++) {
            for (int j = i + 1; j < count; j++) {
                if (courses[i].getCode().compareTo(courses[j].getCode()) > 0) {
                    Course temp = courses[i];
                    courses[i] = courses[j];
                    courses[j] = temp;
                }
            }
        }
    }

    public String toString() {
        String result = "";
        for (int i = 0; i < count; i++) {
            if (courses[i] != null) {
                result += courses[i].toString() + "\n";
            }
        }
        return result;
    }
}
