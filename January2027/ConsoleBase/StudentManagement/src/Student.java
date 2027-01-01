package January2027.ConsoleBase.StudentManagement.src;

public class Student {
    private int id;
    private String Name;
    private int age;
    private String course;

    public Student(int is, String Name, int age, String course){
        this.id=id;
        this.Name=Name;
        this.age=age;
        this.course=course;
    }

    // getter Setter 
    public int getId(){
        return id;

    }
    public String getName(){
        return Name;
    }

    public int getAge(){
        return age;

    }
    public String getCourse(){
        return course;
    }



    public void setName(String Name){
        this.Name=Name;
    }
    public void setAge(int age){
        this.age=age;
    }
    public void setCourse(String course){
        this.course=course;
    }

    public void displayStudent(){
        System.out.println("Student ID: "+ id);
        System.out.println("Student Name: "+ Name);
        System.out.println("Student Age: "+ age);
        System.out.println("Student Course: "+ course);
        System.out.println("-------------------------------");
    }
}
