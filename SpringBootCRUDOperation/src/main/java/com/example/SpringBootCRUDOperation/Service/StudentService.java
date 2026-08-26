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

        studentReq.setDeleted(false); // Set false delete marker By default.
        return studentRepository.save(studentReq);
    }

    // Get one student
    public Student getOneStudent(Long id){
        Optional<Student> studentResp = studentRepository.findByIdAndDeletedIsFalse(id);

        if (studentResp.isPresent()){
            return studentResp.get();
        }
        return null;
    }

    // Get all student
    public List<Student> getAllStudent(){
        return studentRepository.findByDeletedIsFalse();
    }

    //update student
    public Student updateStudent(Long id, Student studentReq){
        Optional<Student> existingStudent =studentRepository.findByIdAndDeletedIsFalse(id);

        if (existingStudent.isEmpty()){
            return null;
        }

        Student studentToSave = existingStudent.get();

        studentToSave.setName(studentReq.getName());
        studentToSave.setRollNo(studentReq.getRollNo());
        studentToSave.setSubject(studentReq.getSubject());
        studentToSave.setEmail(studentReq.getEmail());
        studentToSave.setAge(studentReq.getAge());
        studentToSave.setDeleted(false);

        return studentRepository.save(studentToSave);
    }

    // Delete student
    public Boolean deleteStudent(Long id){
        boolean isStudent = studentRepository.existsById(id);

        if (!isStudent) return false;

        studentRepository.deleteById(id);
        return true;
    }

    // Soft Delete
    public boolean deleteStudentSoftly(Long id){
        // we have three works to do here

        // get record
        Optional<Student> existingStudent = studentRepository.findByIdAndDeletedIsFalse(id);
        if (existingStudent.isEmpty()){
            return false;
        }

        // set delete = 1
        Student studentToSave = existingStudent.get();
        studentToSave.setDeleted(true);

        // save
        studentRepository.save(studentToSave);
        return true;
    }
}
