package repo;

import model.Student;

import java.util.HashMap;
import java.util.Map;

public class StudentRepository {

    private Map<Integer, Student> studentMap = new HashMap<>();

    public void save(Student student) {
        studentMap.put(student.getId(), student);
    }

    public Student findById(int id) {
        return studentMap.get(id);
    }

    public Map<Integer,Student> findAll() {
        return studentMap;
    }

    public void deleteById(int id) {
        studentMap.remove(id);
    }

    public void update(Student student) {
        studentMap.put(student.getId(), student);
    }



}
