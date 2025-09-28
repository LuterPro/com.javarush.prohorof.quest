package com.spaceQuest.controller;

import com.spaceQuest.model.GameState;
import com.spaceQuest.service.GameService;
import com.spaceQuest.service.GameSessionService;
import com.spaceQuest.util.ControllerConstants;
import com.spaceQuest.util.GameConstants;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet(ControllerConstants.PAGE_GAME)
public class GameServlet extends HttpServlet {
    private final GameService gameService = new GameService();
    private final GameSessionService sessionService = new GameSessionService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);

        if (session == null) {
            resp.sendRedirect(req.getContextPath() + ControllerConstants.PAGE_WELCOME);
            return;
        }

        GameState gameState = (GameState) session.getAttribute(GameConstants.SESSION_GAME_STATE);

        if (gameState == null) {
            resp.sendRedirect(req.getContextPath() + ControllerConstants.PAGE_WELCOME);
            return;
        }

        req.setAttribute(ControllerConstants.PARAMETER_GAME_STATE, gameState);
        req.getRequestDispatcher(ControllerConstants.PAGE_GAME + ControllerConstants.PAGE_EXTENSION).forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        HttpSession session = req.getSession();

        if (session == null) {
            resp.sendRedirect(req.getContextPath() + ControllerConstants.PAGE_WELCOME);
            return;
        }

        GameState gameState = (GameState) session.getAttribute(GameConstants.SESSION_GAME_STATE);

        if (gameState == null) {
            resp.sendRedirect(req.getContextPath() + ControllerConstants.PAGE_WELCOME);
            return;
        }

        String action = req.getParameter(ControllerConstants.PARAMETER_ACTION);

        if (ControllerConstants.PARAMETER_CHOICE.equals(action)) {
            String choice = req.getParameter(ControllerConstants.PARAMETER_CHOICE);
            GameState newState = gameService.processChoice(gameState, choice);
            session.setAttribute(GameConstants.SESSION_GAME_STATE, newState);

            if (newState.isGameOver()) {
                sessionService.updatePlayerStats(session, newState.getScore());
                resp.sendRedirect(req.getContextPath() + ControllerConstants.PAGE_RESULT);
                return;
            }
        } else if (ControllerConstants.PARAMETER_RESTART.equals(action)) {
            sessionService.resetGame(session);
        }

        resp.sendRedirect(req.getContextPath() + ControllerConstants.PAGE_GAME);
    }
}
