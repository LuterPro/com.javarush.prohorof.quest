package com.spaceQuest.model;

import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
public class Player implements Serializable {
    private String name;
    private int gamesPlayed;
    private int totalScore;

    public Player(String name) {
        this.name = name;
        this.gamesPlayed = 0;
        this.totalScore = 0;
    }

    public void addGameResult(int score) {
        this.gamesPlayed++;
        this.totalScore += score;
    }
}
