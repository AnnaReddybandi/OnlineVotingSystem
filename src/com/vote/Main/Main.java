package com.vote.Main;

import com.vote.service.*;
import com.vote.util.SetupUtil;
import com.vote.util.Session;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // initialize files + admin
        SetupUtil.init();

        // load all data
        StudentService.load();
        CandidateService.load();
        VotingService.load();

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n==== ONLINE VOTING SYSTEM ====");
            System.out.println("1. Student Module");
            System.out.println("2. Candidate Module");
            System.out.println("3. Voting Module");
            System.out.println("4. Admin Module");
            System.out.println("0. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1 -> studentMenu(sc);
                case 2 -> candidateMenu(sc);
                case 3 -> votingMenu(sc);
                case 4 -> adminMenu(sc);
                case 0 -> {
                    System.out.println("Exiting System...");
                    System.exit(0);
                }
                default -> System.out.println("Invalid Choice!");
            }
        }
    }

    // ---------------- STUDENT MENU ----------------
    static void studentMenu(Scanner sc) {

        while (true) {

            System.out.println("\n--- STUDENT MODULE ---");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Forgot Password");
            System.out.println("4. Change Password");
            System.out.println("5. View Profile");
            System.out.println("6. Logout");
            System.out.println("7. Back");

            int ch = sc.nextInt();

            switch (ch) {

                case 1 -> StudentService.register(sc);
                case 2 -> StudentService.login(sc);
                case 3 -> StudentService.forgotPassword(sc);
                case 4 -> StudentService.changePassword(sc);
                case 5 -> StudentService.viewProfile();
                case 6 -> StudentService.logout();
                case 7 -> { return; }

                default -> System.out.println("Invalid choice!");
            }
        }
    }

    // ---------------- CANDIDATE MENU ----------------
    static void candidateMenu(Scanner sc) {

        while (true) {

            System.out.println("\n--- CANDIDATE MODULE ---");
            System.out.println("1. Add Candidate");
            System.out.println("2. Display Candidates");
            System.out.println("3. Update Candidate");
            System.out.println("4. Delete Candidate");
            System.out.println("5. Search Candidate");
            System.out.println("6. Back");

            int ch = sc.nextInt();

            switch (ch) {

                case 1 -> CandidateService.add(sc);
                case 2 -> CandidateService.display();
                case 3 -> CandidateService.update(sc);
                case 4 -> CandidateService.delete(sc);
                case 5 -> CandidateService.search(sc);
                case 6 -> { return; }

                default -> System.out.println("Invalid choice!");
            }
        }
    }

    // ---------------- VOTING MENU ----------------
    static void votingMenu(Scanner sc) {

        while (true) {

            System.out.println("\n--- VOTING MODULE ---");
            System.out.println("1. Cast Vote");
            System.out.println("2. Check Voting Status");
            System.out.println("3. Back");

            int ch = sc.nextInt();

            switch (ch) {

                case 1 -> {
                    if (Session.currentStudentId == null) {
                        System.out.println("Please login through the Student Module before voting.");
                        break;
                    }
                    VotingService.castVote(sc, Session.currentStudentId);
                }

                case 2 -> {
                    if (Session.currentStudentId == null) {
                        System.out.println("Please login through the Student Module to view voting status.");
                        break;
                    }
                    VotingService.checkStatus(Session.currentStudentId);
                }

                case 3 -> { return; }

                default -> System.out.println("Invalid choice!");
            }
        }
    }

    // ---------------- ADMIN MENU ----------------
    static void adminMenu(Scanner sc) {

        System.out.print("Admin ID: ");
        String id = sc.next();

        System.out.print("Password: ");
        String pass = sc.next();

        if (!AdminService.login(id, pass)) {
            System.out.println("Invalid Admin Credentials!");
            return;
        }

        while (true) {

            System.out.println("\n--- ADMIN MODULE ---");
            System.out.println("1. View Candidates");
            System.out.println("2. View Total Votes");
            System.out.println("3. View Result");
            System.out.println("4. Back");

            int ch = sc.nextInt();

            switch (ch) {

                case 1 -> CandidateService.display();
                case 2 -> AdminService.totalVotes();
                case 3 -> AdminService.result();
                case 4 -> { return; }

                default -> System.out.println("Invalid choice!");
            }
        }
    }
}