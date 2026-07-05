package com.vote.service;

import com.vote.model.Candidate;
import com.vote.util.FileUtil;

import java.util.*;

public class CandidateService {

    public static HashMap<Integer, Candidate> candidates = new HashMap<>();
    private static final String FILE = "data/candidates.txt";

    // ---------------- ADD CANDIDATE ----------------
    public static void add(Scanner sc) {

        System.out.print("Enter Candidate ID: ");
        int id = sc.nextInt();

        if (candidates.containsKey(id)) {
            System.out.println("Candidate already exists!");
            return;
        }

        System.out.print("Enter Name: ");
        String name = sc.next();

        System.out.print("Enter Party: ");
        String party = sc.next();

        Candidate c = new Candidate(id, name, party, 0);
        candidates.put(id, c);

        save();
        System.out.println("Candidate added successfully!");
    }

    // ---------------- DISPLAY ----------------
    public static void display() {

        if (candidates.isEmpty()) {
            System.out.println("No candidates found!");
            return;
        }

        System.out.println("\n--- CANDIDATE LIST ---");

        for (Candidate c : candidates.values()) {
            System.out.println(
                    "ID: " + c.getId() +
                    " | Name: " + c.getName() +
                    " | Party: " + c.getParty() +
                    " | Votes: " + c.getVotes()
            );
        }
    }

    // ---------------- UPDATE ----------------
    public static void update(Scanner sc) {

        System.out.print("Enter Candidate ID: ");
        int id = sc.nextInt();

        Candidate c = candidates.get(id);

        if (c == null) {
            System.out.println("Candidate not found!");
            return;
        }

        System.out.print("Enter New Name: ");
        c.setName(sc.next());

        System.out.print("Enter New Party: ");
        c.setParty(sc.next());

        save();
        System.out.println("Candidate updated!");
    }

    // ---------------- DELETE ----------------
    public static void delete(Scanner sc) {

        System.out.print("Enter Candidate ID: ");
        int id = sc.nextInt();

        if (candidates.remove(id) != null) {
            save();
            System.out.println("Candidate deleted!");
        } else {
            System.out.println("Candidate not found!");
        }
    }

    // ---------------- SEARCH ----------------
    public static void search(Scanner sc) {

        System.out.print("Enter Name: ");
        String name = sc.next();

        boolean found = false;

        for (Candidate c : candidates.values()) {
            if (c.getName().equalsIgnoreCase(name)) {
                System.out.println(
                        "ID: " + c.getId() +
                        " | Name: " + c.getName() +
                        " | Party: " + c.getParty() +
                        " | Votes: " + c.getVotes()
                );
                found = true;
            }
        }

        if (!found) {
            System.out.println("No candidate found!");
        }
    }

    // ---------------- LOAD FILE ----------------
    public static void load() {

        List<String> data = FileUtil.read(FILE);

        for (String line : data) {

            String[] p = line.split(",");

            Candidate c = new Candidate(
                    Integer.parseInt(p[0]),
                    p[1],
                    p[2],
                    Integer.parseInt(p[3])
            );

            candidates.put(c.getId(), c);
        }
    }

    // ---------------- SAVE FILE ----------------
    public static void save() {

        List<String> data = new ArrayList<>();

        for (Candidate c : candidates.values()) {
            data.add(c.toString());
        }

        FileUtil.write(FILE, data);
    }
}