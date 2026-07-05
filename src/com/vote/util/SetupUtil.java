package com.vote.util;

import java.io.File;
import java.io.FileWriter;

public class SetupUtil {

    public static void init() {

        try {
            File folder = new File("data");
            if (!folder.exists()) folder.mkdir();

            createFile("data/students.txt");
            createFile("data/candidates.txt");
            createFile("data/votes.txt");

            File admin = new File("data/admin.txt");
            if (!admin.exists()) {
                admin.createNewFile();
                FileWriter fw = new FileWriter(admin);
                fw.write("admin,admin123");
                fw.close();
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private static void createFile(String path) throws Exception {
        File f = new File(path);
        if (!f.exists()) f.createNewFile();
    }
}