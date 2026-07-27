package com.example.sms.entity; 
 
import jakarta.persistence.Entity; 
import jakarta.persistence.GeneratedValue; 
import jakarta.persistence.GenerationType; 
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator; 
 
@Entity 
public class Student { 
 
	@Id 
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "student_seq") 
	@SequenceGenerator( 
	        name = "student_seq", 
	        sequenceName = "STUDENT_SEQ", 
	        allocationSize = 1 
	) 
	private Long id;
 
    private String firstName; 
    private String lastName; 
    private String email; 
    private String course; 
    private String mobile; 
 
    public Student() { 
    } 
 
    public Student(Long id, String firstName, String lastName, 
                   String email, String course, String mobile) { 
        this.id = id; 
        this.firstName = firstName; 
        this.lastName = lastName; 
        this.email = email; 
        this.course = course; 
        this.mobile = mobile; 
    } 
 
    public Long getId() { 
        return id; 
    } 
 
    public void setId(Long id) { 
        this.id = id; 
    } 
 
    public String getFirstName() { 
        return firstName; 
    } 
 
    public void setFirstName(String firstName) { 
        this.firstName = firstName; 
    } 
 
    public String getLastName() { 
        return lastName; 
    } 
 
    public void setLastName(String lastName) { 
        this.lastName = lastName; 
    } 
 
    public String getEmail() { 
        return email; 
    } 
 
    public void setEmail(String email) { 
        this.email = email; 
    } 
 
    public String getCourse() { 
        return course; 
    } 
 
    public void setCourse(String course) { 
        this.course = course; 
    } 
 
    public String getMobile() { 
        return mobile; 
    } 
 
    public void setMobile(String mobile) { 
        this.mobile = mobile; 
    } 
}