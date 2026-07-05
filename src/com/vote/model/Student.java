package com.vote.model;

public class Student {

    private String id;
    private String name;
    private String password;
    private String securityQuestion;
    private String securityAnswer;
    private boolean voted;

    public Student() {}

    public Student(String id, String name, String password, String securityQuestion, String securityAnswer, boolean voted) {
        this.id = id;
        this.name = name;
        this.password = password;
        this.securityQuestion = securityQuestion;
        this.securityAnswer = securityAnswer;
        this.voted = voted;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPassword() {
        return password;
    }

    public String getSecurityQuestion() {
        return securityQuestion;
    }

    public String getSecurityAnswer() {
        return securityAnswer;
    }

    public boolean isVoted() {
        return voted;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setVoted(boolean voted) {
        this.voted = voted;
    }

    @Override
    public String toString() {
        return id + "," + name + "," + password + "," + securityQuestion + "," + securityAnswer + "," + voted;
    }
}