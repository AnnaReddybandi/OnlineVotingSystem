package com.vote.service;

import com.vote.model.Student;
import com.vote.util.FileUtil;
import com.vote.util.Session;
import com.vote.util.ValidationUtil;

import java.util.*;

public class StudentService {

    public static HashMap<String, Student> students = new HashMap<>();
    private static final String FILE = "data/students.txt";

    // ---------------- REGISTER ----------------
    public static void register(Scanner sc) {

        System.out.print("Enter Student ID: ");
        String id = sc.next();

        if (students.containsKey(id)) {
            System.out.println("Student already exists!");
            return;
        }

        System.out.print("Enter Name: ");
        String name = sc.next();

        System.out.print("Enter Password: ");
        String password = sc.next();

        if (!ValidationUtil.isPasswordValid(password)) {
            System.out.println("Weak password! Use letters + numbers (min 6 chars)");
            return;
        }

        System.out.print("Enter Security Question: ");
        String question = sc.next();

        System.out.print("Enter Security Answer: ");
        String ans = sc.next();

        Student s = new Student(id, name, password, question, ans, false);
        students.put(id, s);

        save();
        System.out.println("Registration Successful!");
    }

    // ---------------- LOGIN ----------------
    public static void login(Scanner sc) {

        System.out.print("Enter ID: ");
        String id = sc.next();

        System.out.print("Enter Password: ");
        String pass = sc.next();

        Student s = students.get(id);

        if (s != null && s.getPassword().equals(pass)) {
            Session.currentStudentId = id;
            System.out.println("Login Successful!");
        } else {
            System.out.println("Invalid Credentials!");
        }
    }

    // ---------------- LOGOUT ----------------
    public static void logout() {
        Session.currentStudentId = null;
        System.out.println("Logged out successfully!");
    }

    // ---------------- VIEW PROFILE ----------------
    public static void viewProfile() {

        if (Session.currentStudentId == null) {
            System.out.println("Please login first!");
            return;
        }

        Student s = students.get(Session.currentStudentId);

        System.out.println("\n--- PROFILE ---");
        System.out.println("ID: " + s.getId());
        System.out.println("Name: " + s.getName());
        System.out.println("Voted: " + s.isVoted());
    }

    // ---------------- CHANGE PASSWORD ----------------
    public static void changePassword(Scanner sc) {

        if (Session.currentStudentId == null) {
            System.out.println("Login required!");
            return;
        }

        Student s = students.get(Session.currentStudentId);

        System.out.print("Enter Old Password: ");
        String old = sc.next();

        if (!s.getPassword().equals(old)) {
            System.out.println("Wrong password!");
            return;
        }

        System.out.print("Enter New Password: ");
        String newPass = sc.next();

        if (!ValidationUtil.isPasswordValid(newPass)) {
            System.out.println("Weak password!");
            return;
        }

        s.setPassword(newPass);
        save();

        System.out.println("Password updated successfully!");
    }

    // ---------------- FORGOT PASSWORD ----------------
    public static void forgotPassword(Scanner sc) {

        System.out.print("Enter Student ID: ");
        String id = sc.next();

        Student s = students.get(id);

        if (s == null) {
            System.out.println("Student not found!");
            return;
        }

        System.out.println("Security Question: " + s.getSecurityQuestion());
        System.out.print("Enter Security Answer: ");
        String ans = sc.next();

        if (s.getSecurityAnswer().equalsIgnoreCase(ans)) {

            System.out.print("Enter New Password: ");
            String newPass = sc.next();

            if (!ValidationUtil.isPasswordValid(newPass)) {
                System.out.println("Weak password!");
                return;
            }

            s.setPassword(newPass);
            save();

            System.out.println("Password reset successful!");
        } else {
            System.out.println("Incorrect security answer!");
        }
    }

    // ---------------- LOAD FROM FILE ----------------
    public static void load() {

        List<String> data = FileUtil.read(FILE);

        for (String line : data) {
            String[] p = line.split(",");

            Student s = new Student(
                    p[0],
                    p[1],
                    p[2],
                    p[3],
                    p[4],
                    Boolean.parseBoolean(p[5])
            );

            students.put(p[0], s);
        }
    }

    // ---------------- SAVE TO FILE ----------------
    public static void save() {

        List<String> data = new ArrayList<>();

        for (Student s : students.values()) {
            data.add(s.toString());
        }

        FileUtil.write(FILE, data);
    }
}