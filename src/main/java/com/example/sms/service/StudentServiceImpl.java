package com.example.sms.service; 
 
import java.util.List; 
 
import org.springframework.stereotype.Service; 
 
import com.example.sms.entity.Student; 
import com.example.sms.repository.StudentRepository; 
 
@Service 
public class StudentServiceImpl implements StudentService { 
 
    private final StudentRepository repository; 
 
    public StudentServiceImpl(StudentRepository repository) { 
        this.repository = repository; 
    } 
 
    @Override 
    public List<Student> getAllStudents() { 
        return repository.findAll(); 
    } 
 
    @Override 
    public void saveStudent(Student student) { 
        repository.save(student); 
    } 
 
    @Override 
    public Student getStudentById(Long id) { 
        return repository.findById(id).orElse(null); 
    } 
 
    @Override 
    public void deleteStudent(Long id) { 
        repository.deleteById(id); 
    } 
 
}