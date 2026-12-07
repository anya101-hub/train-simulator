package com.example.testing2.Model;

import com.example.testing2.Model.*;


import java.io.IOException;

public class SimulationTester {
    public static void main(String[] args) {
        try {
            Line line = new Line("NEL");
            Simulation sim = new Simulation(line);
            sim.addTrain(new Train("TRA1", sim.getLine()));
            for (int i = 0; i < 9; i++) {
                sim.tick();
            }
            System.out.println(sim);
        }
        catch (IOException e) {
            System.out.println("Unable to read file");
        }
    }
}
