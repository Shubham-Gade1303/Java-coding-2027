package January2027.ConsoleBase.StudentManagement.src;


import java.util.ArrayList;

public class StudentService {

    // Create ArrayList
    ArrayList<Student> students = new ArrayList<>();

    // 1. Add Student
    public void addStudent(Student student) {

        // Check duplicate ID
        for (Student s : students) {
            if (s.getId() == student.getId()) {
                System.out.println("Student ID already exists!");
                return;
            }
        }

        students.add(student);
        System.out.println("Student Added Successfully!");
    }

    // 2. View All Students
    public void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No Student Records Found!");
            return;
        }

        for (Student s : students) {
            s.displayStudent();
        }
    }

    // 3. Search Student
    public void searchStudent(int id) {

        for (Student s : students) {

            if (s.getId() == id) {
                System.out.println("Student Found!");
                s.displayStudent();
                return;
            }
        }

        System.out.println("Student Not Found!");
    }

    // 4. Update Student
    public void updateStudent(int id, String name,
                              int age, String course) {

        for (Student s : students) {

            if (s.getId() == id) {

                s.setName(name);
                s.setAge(age);
                s.setCourse(course);

                System.out.println("Student Updated Successfully!");
                return;
            }
        }

        System.out.println("Student Not Found!");
    }

    // 5. Delete Student
    public void deleteStudent(int id) {

        for (Student s : students) {

            if (s.getId() == id) {

                students.remove(s);

                System.out.println("Student Deleted Successfully!");
                return;
            }
        }

        System.out.println("Student Not Found!");
    }
}
