package com.klef.fsad;

import org.springframework.stereotype.Component;

@Component
public class Certification {
    private int id = 101;
    private String name = "Java";
    private String dateOfCompletion = "2026";

    public String toString() {
        return "Certification [id=" + id + ", name=" + name + ", date=" + dateOfCompletion + "]";
    }
}
