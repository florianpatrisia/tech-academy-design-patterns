package com.f1.racing.f1racing.model;

import com.f1.racing.f1racing.strategy.DrivingStrategy;
import lombok.*;

import jagithubva.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class F1Driver {

    private Long id;
    private String name;
    private int age;
    private String team;
    private double points;
    private List<String> raceWins;
    private DrivingStrategy drivingStrategy;
}
