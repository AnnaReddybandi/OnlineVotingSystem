package com.vote.service;

import com.vote.model.Candidate;

import com.vote.util.FileUtil;

import java.util.List;

public class AdminService {

    private static final String FILE = "data/admin.txt";

    // ---------------- LOGIN ----------------
    public static boolean login(String u, String p) {
        List<String> lines = FileUtil.read(FILE);

        if (lines.isEmpty()) return false;

        String[] creds = lines.get(0).split(",");
        return creds.length >= 2 && creds[0].equals(u) && creds[1].equals(p);
    }

    // ---------------- TOTAL VOTES ----------------
    public static void totalVotes() {

        System.out.println("\n--- TOTAL VOTES ---");

        for (Candidate c : CandidateService.candidates.values()) {
            System.out.println(c.getName() + " -> " + c.getVotes());
        }
    }

    // ---------------- RESULT ----------------
    public static void result() {

        Candidate winner = null;
        Candidate runner = null;

        for (Candidate c : CandidateService.candidates.values()) {

            if (winner == null || c.getVotes() > winner.getVotes()) {
                runner = winner;
                winner = c;

            } else if (runner == null || c.getVotes() > runner.getVotes()) {
                runner = c;
            }
        }

        System.out.println("\n--- RESULT ---");

        if (winner != null) {
            System.out.println("Winner: " + winner.getName()
                    + " (" + winner.getVotes() + " votes)");
        }

        if (runner != null) {
            System.out.println("Runner-up: " + runner.getName()
                    + " (" + runner.getVotes() + " votes)");
        }
    }
}