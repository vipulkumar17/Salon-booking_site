package com.salon.salon_booking.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

@Entity
@Table(name="users")

public class User{

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;


    private String name;

    private String email;
    private String password;

    private String role;

    public User(){

    }

    public User(String name,String email,String password,String role){
        this.name=name;
        this.email=email;
        this.password=password;
        this.role=role;
    }

    public Long getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public String getEmail(){
        return email;
    }

    public void setPassword(String password){
        this.password=password;
    }
    public String getRole(){
        return role;
    }

    public void setRole(String role){
        this.role=role;
    }
}