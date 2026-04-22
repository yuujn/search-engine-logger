package com.pluralsight;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class App {
    static Scanner scan = new Scanner(System.in);

    public static void main(String[] args) throws IOException {
        FileWriter logFileWriter = new FileWriter("logs.txt");
        BufferedWriter bufferedLogWriter = new BufferedWriter(logFileWriter);
        log(bufferedLogWriter, "launch");

        boolean isMainLoopRunning = true;
        while (isMainLoopRunning) {
            System.out.print("Enter a search term (X to exit): ");
            String search = scan.nextLine();
            if (search.equalsIgnoreCase("x")) {
                isMainLoopRunning = false;
            } else {
                log(bufferedLogWriter, String.format("search : %s", search));
            }
        }

        log(bufferedLogWriter, "exit");
        bufferedLogWriter.close();
    }

    static String logDateTime() {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("yyyy-MM-dd hh:mm:ss");
        return now.format(fmt);
    }

    static void log(BufferedWriter logWriter, String msg) throws IOException {
        logWriter.append(String.format("%s %s", logDateTime(), msg));
        logWriter.newLine();
    }
}
