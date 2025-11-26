package com.f1.racing.f1racing.service;

import com.f1.racing.f1racing.model.F1Driver;
import java.util.ArrayList;
import java.util.List;

public final class RaceManager {

    private static RaceManager instance;

    private List<F1Driver> drivers = new ArrayList<>();
    private boolean raceStarted = false;
    private int totalLaps = 0;

    private RaceManager() {
    }

    public static RaceManager getInstance() {
        if (instance == null) {
            instance = new RaceManager();
        }
        return instance;
    }

    public void addDriver(F1Driver driver) {
        drivers.add(driver);
    }

    public void startRace() {
        if (!raceStarted) {
            raceStarted = true;
            System.out.println("The race has started!");
        }
    }

    public void showRaceStatus() {
        System.out.println("\nRACE STATUS");
        System.out.println("Race started: " + raceStarted);
        System.out.println("Total laps: " + totalLaps);
        System.out.println("Drivers:");

        for (F1Driver d : drivers) {
            System.out.println("Name: " + d.getName() + ", Strategy: " + d.getDrivingStrategy().getClass().getSimpleName()
            );
        }
    }
}
