package com.example.testing2.Model;

import com.example.testing2.Model.Station;

public class StationTester {
    public static void main(String[] args) {
        Station s1 = new Station("Punggol Coast", "NE18");
        System.out.println(s1);

        Station s2 = new Station(s1);
        System.out.println(s2);
    }
}
