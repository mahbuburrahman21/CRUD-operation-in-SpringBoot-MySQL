package com.example.SpringBootCRUDOperation.Service;

import com.example.SpringBootCRUDOperation.Entity.Student;
import com.example.SpringBootCRUDOperation.Repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }

    // Create student
    public Student createStudent(Student studentReq){
        // business logic

        Student studentResp = studentRepository.save(studentReq);
        return studentResp;
    }

    // Get one student
    public Student getOneStudent(Long id){
        // business logic

        Student studentResp = studentRepository.findById(id).orElse(null);
        return studentResp;
    }

    // Get all student
    public List<Student> getAllStudent(){
        List<Student> studentList = studentRepository.findAll();
        return studentList;
    }

    //update student
    public Student updateStudent(Long id, Student studentReq){
        Optional<Student> existingStudent =studentRepository.findById(id);

        if (existingStudent.isEmpty()){
            return null;
        }

        Student studentToSave = existingStudent.get();

        studentToSave.setName(studentReq.getName());
        studentToSave.setRollNo(studentReq.getRollNo());
        studentToSave.setSubject(studentReq.getSubject());
        studentToSave.setEmail(studentReq.getEmail());
        studentToSave.setAge(studentReq.getAge());

        return studentRepository.save(studentToSave);
    }

    // Delete student
    public Boolean deleteStudent(Long id){
        Boolean isStudent = studentRepository.existsById(id);

        if (!isStudent) return false;

        studentRepository.deleteById(id);
        return true;
    }
}
