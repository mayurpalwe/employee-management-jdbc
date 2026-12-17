package com.tka.jdbc_4;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Person {
    private String name;
    private int age;
    private String city;
    private String email;

    // 2-arg constructor
    public Person(String name, int age) {
        this(name, age, "Not Set", "Not Set");
    }

    // keep age valid
    public void setAge(int age) {
        if (age >= 0) {
            this.age = age;
        } else {
            System.out.println("Age cannot be negative. Setting to 0.");
            this.age = 0;
        }
    }

    // basic email check
    public void setEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            this.email = "Not Set";
        } else if (email.contains("@")) {
            this.email = email;
        } else {
            System.out.println("Invalid email. Setting to Not Set.");
            this.email = "Not Set";
        }
    }

    // overloaded methods
    public void updateContact(String city) {
        this.city = city;
    }

    public void updateContact(String city, String email) {
        this.city = city;
        setEmail(email);
    }

    public String getRole() {
        return "Person";
    }

    public void displayDetails() {
        System.out.println("Name          -: " + name);
        System.out.println("Age           -: " + age);
        System.out.println("City          -: " + city);
        System.out.println("Email         -: " + email);
    }
}