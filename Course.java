public class Course {
    private String name;
    private String code;

    public Course(String name, String code) {
        this.name = name;
        this.code = code;
    }
    public Course(Course other, String newCode){
        this.name = other.name;
        this.code = newCode;
    }
    public String getName(){
        return this.name;
    }
    public String getCode(){
        return this.code;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setCode(String code){
        this.code = code;
    }
    @Override
    public String toString() {
        return this.name + " " + this.code;
    }
}
