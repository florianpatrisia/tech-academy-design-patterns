package com.f1.racing.f1racing;

import com.f1.racing.f1racing.model.F1Driver;
import com.f1.racing.f1racing.service.RaceManager;
import com.f1.racing.f1racing.strategy.AggressiveStrategy;
import com.f1.racing.f1racing.strategy.DefensiveStrategy;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

import java.util.List;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class F1RacingApplication {

    public static void main(String[] args) {
        RaceManager raceManager = RaceManager.getInstance();

        F1Driver hamilton = new F1Driver(1L, "Lewis Hamilton", 40, "Mercedes", 30, List.of("Las Vegas"),  new AggressiveStrategy());
        F1Driver verstappen = new F1Driver(2L, "Max Verstappen", 35,  "Red Bull", 50, List.of("Monaco"),  new DefensiveStrategy());

        raceManager.addDriver(hamilton);
        raceManager.addDriver(verstappen);

        raceManager.startRace();
        raceManager.showRaceStatus();

        hamilton.setDrivingStrategy(new DefensiveStrategy());
        System.out.println("\nAfter changing Hamilton's strategy:");
        raceManager.showRaceStatus();
    }
}
