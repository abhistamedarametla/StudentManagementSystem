package com.example.sms.controller; 
 
import org.springframework.stereotype.Controller; 
import org.springframework.ui.Model; 
import org.springframework.web.bind.annotation.*; 
 
import com.example.sms.entity.Student; 
import com.example.sms.service.StudentService; 
 
@Controller 
public class StudentController { 
 
    private final StudentService service; 
 
    public StudentController(StudentService service) { 
        this.service = service; 
    } 
 
    // Display all students 
    @GetMapping("/") 
    public String viewHomePage(Model model) { 
 
        model.addAttribute("students", service.getAllStudents()); 
 
        return "index"; 
    } 
 
    // Show Add Student Page 
    @GetMapping("/showNewStudentForm") 
    public String showNewStudentForm(Model model) { 
 
        Student student = new Student(); 
 
        model.addAttribute("student", student); 
 
        return "addStudent"; 
    } 
 
    // Save Student 
    @PostMapping("/saveStudent") 
    public String saveStudent(@ModelAttribute("student") Student student) { 
 
        service.saveStudent(student); 
 
        return "redirect:/"; 
    } 
 
    // Edit Student 
    @GetMapping("/showFormForUpdate/{id}") 
    public String showFormForUpdate(@PathVariable("id") Long id, 
                                    Model model) { 
 
        Student student = service.getStudentById(id); 
 
        model.addAttribute("student", student); 
 
        return "editStudent"; 
    } 
 
    // Delete Student 
    @GetMapping("/deleteStudent/{id}") 
    public String deleteStudent(@PathVariable("id") Long id) { 
 
        service.deleteStudent(id); 
 
        return "redirect:/"; 
    } 
 
}