package ui;

import repo.StudentRepository;
import service.StudentService;

public class StudentController {
    public static void main(String[] args) {

        StudentRepository studentRepository = new StudentRepository();
        StudentService studentService = new StudentService(studentRepository);

        studentService.add(1,"Mushviq","Qoca");
        studentService.add(2,"Namiq","Memmedzade");
        studentService.add(3,"Elmar","Setiyev");
        studentService.add(4,"Fariz","Shirinov");
        studentService.add(5,"Aysu","Zulfuqarli");
        studentService.add(5,"Murad","Elmanoglu");
        studentService.add(6,"Ilham","Rufullayev");
        studentService.add(7,"Vusal","Aliyev");

        System.out.println("____________________________________");
        System.out.println("Butun istifadechiler");
        System.out.println("\n");

        studentService.printAll();

        System.out.println("Id-2 gore silinme ");
        studentService.deleteById(4);
        System.out.println("Silinme emeliyyatindan sonra ");
        studentService.printAll();
        System.out.println("___________");
        studentService.update(1,"Fariz","Shirinov");
        System.out.println();
        studentService.printAll();
        System.out.println("___________________");
        System.out.println("Id-e gore getirme");
        System.out.println(studentService.getById(5));


    }
}
