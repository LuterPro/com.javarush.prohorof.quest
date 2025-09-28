package com.spaceQuest.service;

import com.spaceQuest.model.GameState;
import com.spaceQuest.util.GameConstants;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GameServiceTest {
    private GameService gameService;
    private GameState gameState;

    @BeforeEach
    void setUp() {
        gameService = new GameService();
        gameState = new GameState();
        gameState.setPlayerName("TestPlayer");
    }

    @Test
    void testStartStepInvestigate() {
        gameState.setCurrentStep(GameConstants.STEP_START);
        GameState result = gameService.processChoice(gameState, GameConstants.MOVE_INVESTIGATE);

        assertEquals(GameConstants.STEP_CRASH, result.getCurrentStep());
        assertEquals(10, result.getScore());
        assertFalse(result.isGameOver());
    }

    @Test
    void testStartStepIgnore() {
        gameState.setCurrentStep(GameConstants.STEP_START);
        GameState result = gameService.processChoice(gameState, GameConstants.MOVE_IGNORE);

        assertEquals(GameConstants.STEP_GAME_OVER, result.getCurrentStep());
        assertTrue(result.isGameOver());
        assertFalse(result.isVictory());
    }

    @Test
    void testCrashStepRepair() {
        gameState.setCurrentStep(GameConstants.STEP_CRASH);
        gameState.setScore(10);
        GameState result = gameService.processChoice(gameState, GameConstants.MOVE_REPAIR);

        assertEquals(GameConstants.STEP_ALIEN, result.getCurrentStep());
        assertEquals(30, result.getScore());
        assertFalse(result.isGameOver());
    }

    @Test
    void testCrashStepSearch() {
        gameState.setCurrentStep(GameConstants.STEP_CRASH);
        gameState.setScore(10);
        GameState result = gameService.processChoice(gameState, GameConstants.MOVE_SEARCH);

        assertEquals(GameConstants.STEP_PLANET, result.getCurrentStep());
        assertEquals(25, result.getScore());
        assertFalse(result.isGameOver());
    }

    @Test
    void testAlienStepCommunicate() {
        gameState.setCurrentStep(GameConstants.STEP_ALIEN);
        gameState.setScore(30);
        GameState result = gameService.processChoice(gameState, GameConstants.MOVE_COMMUNICATE);

        assertEquals(GameConstants.STEP_VICTORY, result.getCurrentStep());
        assertTrue(result.isGameOver());
        assertTrue(result.isVictory());
        assertEquals(80, result.getScore());
    }

    @Test
    void testAlienStepAttack() {
        gameState.setCurrentStep(GameConstants.STEP_ALIEN);
        gameState.setScore(30);
        GameState result = gameService.processChoice(gameState, GameConstants.MOVE_ATTACK);

        assertEquals(GameConstants.STEP_GAME_OVER, result.getCurrentStep());
        assertTrue(result.isGameOver());
        assertFalse(result.isVictory());
        assertEquals(30, result.getScore());
    }

    @Test
    void testPlanetStepExplore() {
        gameState.setCurrentStep(GameConstants.STEP_PLANET);
        gameState.setScore(25);
        GameState result = gameService.processChoice(gameState, GameConstants.MOVE_EXPLORE);

        assertEquals(GameConstants.STEP_ESCAPE, result.getCurrentStep());
        assertEquals(50, result.getScore());
        assertFalse(result.isGameOver());
    }

    @Test
    void testPlanetStepMine() {
        gameState.setCurrentStep(GameConstants.STEP_PLANET);
        gameState.setScore(25);
        GameState result = gameService.processChoice(gameState, GameConstants.MOVE_MINE);

        assertEquals(GameConstants.STEP_BLACK_HOLE, result.getCurrentStep());
        assertEquals(35, result.getScore());
        assertFalse(result.isGameOver());
    }

    @Test
    void testEscapeStepBuild() {
        gameState.setCurrentStep(GameConstants.STEP_ESCAPE);
        gameState.setScore(50);
        GameState result = gameService.processChoice(gameState, GameConstants.MOVE_BUILD);

        assertEquals(GameConstants.STEP_VICTORY, result.getCurrentStep());
        assertTrue(result.isGameOver());
        assertTrue(result.isVictory());
        assertEquals(90, result.getScore());
    }

    @Test
    void testEscapeStepWait() {
        gameState.setCurrentStep(GameConstants.STEP_ESCAPE);
        gameState.setScore(50);
        GameState result = gameService.processChoice(gameState, GameConstants.MOVE_WAIT);

        assertEquals(GameConstants.STEP_GAME_OVER, result.getCurrentStep());
        assertTrue(result.isGameOver());
        assertFalse(result.isVictory());
        assertEquals(50, result.getScore());
    }

    @Test
    void testBlackHoleStepCalculate() {
        gameState.setCurrentStep(GameConstants.STEP_BLACK_HOLE);
        gameState.setScore(35);
        GameState result = gameService.processChoice(gameState, GameConstants.MOVE_CALCULATE);

        assertEquals(GameConstants.STEP_VICTORY, result.getCurrentStep());
        assertTrue(result.isGameOver());
        assertTrue(result.isVictory());
        assertEquals(65, result.getScore());
    }

    @Test
    void testBlackHoleStepPanic() {
        gameState.setCurrentStep(GameConstants.STEP_BLACK_HOLE);
        gameState.setScore(35);
        GameState result = gameService.processChoice(gameState, GameConstants.MOVE_PANIC);

        assertEquals(GameConstants.STEP_GAME_OVER, result.getCurrentStep());
        assertTrue(result.isGameOver());
        assertFalse(result.isVictory());
        assertEquals(35, result.getScore());
    }

    @Test
    void testUnknownStep() {
        gameState.setCurrentStep("unknown");
        GameState result = gameService.processChoice(gameState, "any");

        assertEquals(GameConstants.STEP_START, result.getCurrentStep());
        assertEquals(0, result.getScore());
        assertFalse(result.isGameOver());
    }
}