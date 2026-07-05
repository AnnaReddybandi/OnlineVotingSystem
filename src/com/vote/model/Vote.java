package com.vote.model;

public class Vote {

    private String studentId;
    private int candidateId;

    public Vote() {}

    public Vote(String studentId, int candidateId) {
        this.studentId = studentId;
        this.candidateId = candidateId;
    }

    public String getStudentId() {
        return studentId;
    }

    public int getCandidateId() {
        return candidateId;
    }

    @Override
    public String toString() {
        return studentId + "," + candidateId;
    }
}