package com.klef.fsad;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Student {
    private int id = 1;
    private String name = "Sumanth";
    private String gender = "Male";

    @Autowired
    private Certification certification;

    public void display() {
        System.out.println("Student [id=" + id + ", name=" + name + ", gender=" + gender + "]");
        System.out.println(certification);
    }
}
