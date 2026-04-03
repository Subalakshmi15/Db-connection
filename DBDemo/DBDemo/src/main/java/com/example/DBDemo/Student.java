package com.example.DBDemo;


import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name="STUDENT")
public class Student {

    @Id
    @Column(name="ID")
    @GeneratedValue
    private int id;
    @Column(name="MARK")
    private int mark;
    @Column(name="NAAME")
    private String name;
}
