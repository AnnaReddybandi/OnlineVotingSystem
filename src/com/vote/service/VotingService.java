package com.vote.service;

import com.vote.model.Candidate;
import com.vote.model.Student;
import com.vote.model.Vote;
import com.vote.util.FileUtil;
import com.vote.util.Session;

import java.util.*;

public class VotingService {

    public static ArrayList<Vote> voteHistory = new ArrayList<>();
    public static HashMap<String, Boolean> votingStatus = new HashMap<>();

    private static final String FILE = "data/votes.txt";

    // ---------------- CAST VOTE ----------------
    public static void castVote(Scanner sc, String studentId) {

        Student s = StudentService.students.get(studentId);

        if (s == null) {
            System.out.println("Student not found!");
            return;
        }

        if (s.isVoted() || votingStatus.getOrDefault(studentId, false)) {
            System.out.println("You have already voted!");
            return;
        }

        CandidateService.display();

        System.out.print("Enter Candidate ID: ");
        int cid = sc.nextInt();

        Candidate c = CandidateService.candidates.get(cid);

        if (c == null) {
            System.out.println("Invalid Candidate!");
            return;
        }

        // increment vote
        c.incrementVote();

        // mark student voted
        s.setVoted(true);
        votingStatus.put(studentId, true);

        // store history
        voteHistory.add(new Vote(studentId, cid));

        // persist data
        save();
        StudentService.save();
        CandidateService.save();

        System.out.println("Vote Cast Successfully!");
    }

    // ---------------- CHECK STATUS ----------------
    public static void checkStatus(String studentId) {
        boolean status = votingStatus.getOrDefault(studentId, false);
        System.out.println("Voting Status: " + status);
    }

    // ---------------- LOAD ----------------
    public static void load() {

        List<String> data = FileUtil.read(FILE);

        for (String line : data) {

            String[] p = line.split(",");

            Vote v = new Vote(p[0], Integer.parseInt(p[1]));

            voteHistory.add(v);
            votingStatus.put(p[0], true);
        }
    }

    // ---------------- SAVE ----------------
    public static void save() {

        List<String> data = new ArrayList<>();

        for (Vote v : voteHistory) {
            data.add(v.toString());
        }

        FileUtil.write(FILE, data);
    }
}