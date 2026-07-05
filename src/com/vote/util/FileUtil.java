package com.vote.util;

import java.io.*;
import java.util.*;

public class FileUtil {

    public static void write(String path, List<String> data) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(path))) {
            for (String line : data) {
                bw.write(line);
                bw.newLine();
            }
        } catch (Exception e) {
            System.out.println("File write error: " + e.getMessage());
        }
    }

    public static List<String> read(String path) {
        List<String> list = new ArrayList<>();

        try {
            File f = new File(path);
            if (!f.exists()) return list;

            BufferedReader br = new BufferedReader(new FileReader(path));
            String line;

            while ((line = br.readLine()) != null) {
                list.add(line);
            }
            br.close();

        } catch (Exception e) {
            System.out.println("File read error: " + e.getMessage());
        }

        return list;
    }
}