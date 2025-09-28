package com.spaceQuest.service;

import com.spaceQuest.model.GameState;
import com.spaceQuest.util.GameConstants;

public class GameService {

    public GameState processChoice(GameState gameState, String choice) {
        String currentStep = gameState.getCurrentStep();
        GameState newState = new GameState();
        newState.setPlayerName(gameState.getPlayerName());
        newState.setScore(gameState.getScore());

        switch (currentStep) {
            case GameConstants.STEP_START:
                return handleStartStep(choice, newState);
            case GameConstants.STEP_CRASH:
                return handleCrashStep(choice, newState);
            case GameConstants.STEP_ALIEN:
                return handleAlienStep(choice, newState);
            case GameConstants.STEP_PLANET:
                return handlePlanetStep(choice, newState);
            case GameConstants.STEP_ESCAPE:
                return handleEscapeStep(choice, newState);
            case GameConstants.STEP_BLACK_HOLE:
                return handleBlackHoleStep(choice, newState);
            default:
                newState.setCurrentStep(GameConstants.STEP_START);
                return newState;
        }
    }

    private GameState handleStartStep(String choice, GameState state) {
        if (GameConstants.MOVE_INVESTIGATE.equals(choice)) {
            state.setCurrentStep(GameConstants.STEP_CRASH);
            state.setScore(state.getScore() + 10);
        } else if (GameConstants.MOVE_IGNORE.equals(choice)) {
            state.setCurrentStep(GameConstants.STEP_GAME_OVER);
            state.setGameOver(true);
            state.setVictory(false);
        }
        return state;
    }

    private GameState handleCrashStep(String choice, GameState state) {
        if (GameConstants.MOVE_REPAIR.equals(choice)) {
            state.setCurrentStep(GameConstants.STEP_ALIEN);
            state.setScore(state.getScore() + 20);
        } else if (GameConstants.MOVE_SEARCH.equals(choice)) {
            state.setCurrentStep(GameConstants.STEP_PLANET);
            state.setScore(state.getScore() + 15);
        }
        return state;
    }

    private GameState handleAlienStep(String choice, GameState state) {
        if (GameConstants.MOVE_COMMUNICATE.equals(choice)) {
            state.setCurrentStep(GameConstants.STEP_VICTORY);
            state.setGameOver(true);
            state.setVictory(true);
            state.setScore(state.getScore() + 50);
        } else if (GameConstants.MOVE_ATTACK.equals(choice)) {
            state.setCurrentStep(GameConstants.STEP_GAME_OVER);
            state.setGameOver(true);
            state.setVictory(false);
        }
        return state;
    }

    private GameState handlePlanetStep(String choice, GameState state) {
        if (GameConstants.MOVE_EXPLORE.equals(choice)) {
            state.setCurrentStep(GameConstants.STEP_ESCAPE);
            state.setScore(state.getScore() + 25);
        } else if (GameConstants.MOVE_MINE.equals(choice)) {
            state.setCurrentStep(GameConstants.STEP_BLACK_HOLE);
            state.setScore(state.getScore() + 10);
        }
        return state;
    }

    private GameState handleEscapeStep(String choice, GameState state) {
        if (GameConstants.MOVE_BUILD.equals(choice)) {
            state.setCurrentStep(GameConstants.STEP_VICTORY);
            state.setGameOver(true);
            state.setVictory(true);
            state.setScore(state.getScore() + 40);
        } else if (GameConstants.MOVE_WAIT.equals(choice)) {
            state.setCurrentStep(GameConstants.STEP_GAME_OVER);
            state.setGameOver(true);
            state.setVictory(false);
        }
        return state;
    }

    private GameState handleBlackHoleStep(String choice, GameState state) {
        if (GameConstants.MOVE_CALCULATE.equals(choice)) {
            state.setCurrentStep(GameConstants.STEP_VICTORY);
            state.setGameOver(true);
            state.setVictory(true);
            state.setScore(state.getScore() + 30);
        } else if (GameConstants.MOVE_PANIC.equals(choice)) {
            state.setCurrentStep(GameConstants.STEP_GAME_OVER);
            state.setGameOver(true);
            state.setVictory(false);
        }
        return state;
    }

}
