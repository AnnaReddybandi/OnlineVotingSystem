package com.vote.model;

public class Candidate {

    private int id;
    private String name;
    private String party;
    private int votes;

    public Candidate() {}

    public Candidate(int id, String name, String party, int votes) {
        this.id = id;
        this.name = name;
        this.party = party;
        this.votes = votes;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getParty() {
        return party;
    }

    public int getVotes() {
        return votes;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setParty(String party) {
        this.party = party;
    }

    public void setVotes(int votes) {
        this.votes = votes;
    }

    public void incrementVote() {
        this.votes++;
    }

    @Override
    public String toString() {
        return id + "," + name + "," + party + "," + votes;
    }
}