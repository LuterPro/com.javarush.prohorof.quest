package com.spaceQuest.service;

import com.spaceQuest.model.GameState;
import com.spaceQuest.model.Player;
import com.spaceQuest.util.GameConstants;

import javax.servlet.http.HttpSession;

public class GameSessionService {

    public void initializeGame(HttpSession session, String playerName) {
        if (session == null || playerName == null) {
            throw new IllegalArgumentException("Session and player name cannot be null");
        }

        GameState gameState = new GameState();
        gameState.setPlayerName(playerName);

        Player player = (Player) session.getAttribute(GameConstants.SESSION_PLAYER);
        if (player == null) {
            player = new Player(playerName);
        } else {
            player.setName(playerName);
        }

        session.setAttribute(GameConstants.SESSION_GAME_STATE, gameState);
        session.setAttribute(GameConstants.SESSION_PLAYER, player);
    }

    public void updatePlayerStats(HttpSession session, int score) {
        if (session == null) {
            return;
        }

        Player player = (Player) session.getAttribute(GameConstants.SESSION_PLAYER);
        if (player != null) {
            player.addGameResult(score);
            session.setAttribute(GameConstants.SESSION_PLAYER, player);
        }
    }

    public void resetGame(HttpSession session) {
        if (session == null) {
            return;
        }

        GameState currentState = (GameState) session.getAttribute(GameConstants.SESSION_GAME_STATE);
        if (currentState != null) {
            GameState newState = new GameState();
            newState.setPlayerName(currentState.getPlayerName());
            session.setAttribute(GameConstants.SESSION_GAME_STATE, newState);
        }
    }
}
