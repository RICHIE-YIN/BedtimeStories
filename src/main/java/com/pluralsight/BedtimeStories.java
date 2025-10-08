package com.pluralsight;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Scanner;

public class BedtimeStories {
    static Scanner scanner = new Scanner(System.in);
    static String path;
    
    public static void main(String[] args) {

        try{
            showStories();
        } catch (IllegalArgumentException e) {
            System.out.println("Please select a number from 1 - 3");
        }
    }
    public static void showStories() {
        System.out.println(""" 
            What book would you like to read?
            1.) Goldilocks
            2.) Hansel and Gretel
            3.) Mary had a little lamb
            use number key to make a selection
            """);

        int answer = Integer.parseInt(scanner.nextLine());
        switch(answer) {
            case 1:
                read("src/main/java/com/pluralsight/DataFiles/goldilocks.txt");
                break;
            case 2:
                read("hansel_and_gretel.txt");
                break;
            case 3:
                read("src/main/java/com/pluralsight/DataFiles/mary_had_a_little_lamb.txt");
                break;
            default:
                throw new IllegalArgumentException();
        }
    }

    public static void read(String selection) {
        try {
            FileReader fileReader = new FileReader(selection);
            BufferedReader bufReader = new BufferedReader(fileReader);
            String input;
            int counter = 1;
            while((input = bufReader.readLine()) != null) {
                System.out.println(counter + ". " + input);
                counter++;
            }
            bufReader.close();
        } catch (IllegalArgumentException e) {
            throw new RuntimeException(e);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
