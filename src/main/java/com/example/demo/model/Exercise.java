package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
public class Exercise {
    @Id
    @GeneratedValue
    private Long id;
    private String name;
    private String routine;
    private int pushup;
    private int situp;
    private int squat;
    private int pullup;
}