package com.loki.Docker.FirstApplication.Entity;

//import jakarta.persistence.Entity;
//import jakarta.persistence.GeneratedValue;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
//import lombok.extern.java.Log;

//@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentEntity {
	
	//@GeneratedValue()
    private Long id;
    private String name;
    private String course;
    
    

}
