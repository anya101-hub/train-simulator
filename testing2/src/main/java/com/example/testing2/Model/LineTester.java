package com.example.testing2.Model;
import com.example.testing2.Model.*;


import java.io.IOException;

public class LineTester {
    public static void main(String[] args) {
        try {
            Line line = new Line("NEL");
            System.out.println(line);
        } catch (IOException e) {
            System.out.println("Unable to read file.");
        }
    }
}
