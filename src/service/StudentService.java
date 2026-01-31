package service;

import model.Student;
import repo.StudentRepository;


public class StudentService {

    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public void add(int id , String name , String surname) {
        Student newStudent = new Student(id,name,surname);
        studentRepository.save(newStudent);

//        studentRepository.save(new Student(id,name,surname));
    }

    public Student getById(int id) {
        return studentRepository.findById(id);
    }

    public void deleteById(int id) {
        studentRepository.deleteById(id);
    }

    public void printAll() {
        for (Student student : studentRepository.findAll().values()){
            System.out.println(student);
        }
    }

    public void update(int id , String name , String surname) {
        Student existingStudent = studentRepository.findById(id);
        if (existingStudent != null){
            existingStudent.setName(name);
            existingStudent.setSurname(surname);
            studentRepository.update(existingStudent);
        }else {
            System.out.println("Student not found ");
        }



    }









}
