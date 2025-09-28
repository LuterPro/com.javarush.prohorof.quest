package com.spaceQuest.model;

import com.spaceQuest.util.GameConstants;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
public class GameState implements Serializable {
    private String currentStep;
    private String playerName;
    private int score;
    private boolean gameOver;
    private boolean victory;

    public GameState() {
        this.currentStep = GameConstants.STEP_START;
        this.score = 0;
        this.gameOver = false;
        this.victory = false;
    }
}
