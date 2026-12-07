package com.example.testing2.Model;

import com.example.testing2.Model.*;


import java.io.IOException;

public class TrainTester {
    public static void main(String[] args) {
        try {
            Line line = new Line("NEL");

            Train train = new Train("TRA1", line);

            for (int t = 0; t < 60; t++) {
                System.out.printf("At t = %2d min:   %s\n", t, train);
                train.tick();
            }
        } catch (IOException e) {
            System.out.println("Unable to read file");
        }
    }
}
