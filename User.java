package com.sinuca.user;
import jakarta.persistence.*;
@Entity @Table(name="users")
public class User {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(unique=true,nullable=false) private String email;
 @Column(nullable=false) private String password;
 public User(){} public User(String e,String p){email=e;password=p;}
 public Long getId(){return id;} public String getEmail(){return email;} public String getPassword(){return password;}
 public void setEmail(String e){email=e;} public void setPassword(String p){password=p;}
}