/*
package com.example.library.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
// to specify that this is an entity class
public class Student {
    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY) //auto increment(id)
    private Long id;

    private String name;
    private String email;
    private int age;

    public Student() {} // default or empty constructor no need of autowired 

    public Student(String name, String email, int age) {
        this.name = name;
        this.email = email;
        this.age = age;
    }
    //getters and setters
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    
}
//getters:
//getters get the value and stored in the Database
//setters:
//setters set the value and get the value from the Database
*/