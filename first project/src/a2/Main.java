package a2;
import java.util.Scanner;
import a2.interfaces.ILearnable;
import a2.interfaces.IWorkable;
import a2.models.Employee;
import a2.models.Human;
import a2.models.Student;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        System.out.print("Enter student age: ");
        int age = sc.nextInt();

        System.out.print("Married (true/false): ");
        boolean married = sc.nextBoolean();
        sc.nextLine();

        System.out.print("Enter university: ");
        String university = sc.nextLine();

        System.out.print("Enter grade (float): ");
        float grade = sc.nextFloat();
        sc.nextLine();

        System.out.print("Enter student ID: ");
        String studentId = sc.nextLine();

        Employee employee = new Employee("Amir", 22, true, "Google", 5000.5f);
        Student student = new Student(name, age, married, university, grade, studentId);

        Human humanRef1 = employee;
        Human humanRef2 = student;

        IWorkable workableRef = employee;
        ILearnable learnableRefEmp = employee;
        ILearnable learnableRefStu = student;

        humanRef1.sayHello();
        humanRef1.activity();

        humanRef2.sayHello();
        humanRef2.activity();

        workableRef.work();
        System.out.println(workableRef.getWorkInfo());

        learnableRefEmp.study();
        System.out.println(learnableRefEmp.getLearningInfo());

        learnableRefStu.study();
        System.out.println(learnableRefStu.getLearningInfo());
        student.showStudentId();

        System.out.println("Department: " + Employee.department);

        student.setAge(student.getAge() + 1);
        System.out.println("Student new age: " + student.getAge());

        student.setGrade(student.getGrade() + 0.5f);
        System.out.println("Updated grade: " + student.getGrade());

        student.setUniversity(student.getUniversity() + " (updated)");
        System.out.println("Updated university: " + student.getUniversity());

        employee.setSalary(employee.getSalary() + 1000f);
        System.out.println("Updated salary: " + employee.getSalary());

        employee.setCompany("Microsoft");
        System.out.println("Updated company: " + employee.getCompany());

    }
}
