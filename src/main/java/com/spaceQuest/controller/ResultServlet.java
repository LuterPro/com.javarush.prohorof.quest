package com.spaceQuest.controller;

import com.spaceQuest.model.GameState;
import com.spaceQuest.model.Player;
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

@WebServlet(ControllerConstants.PAGE_RESULT)
public class ResultServlet extends HttpServlet {

    private final GameSessionService sessionService = new GameSessionService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session == null) {
            resp.sendRedirect(req.getContextPath() + ControllerConstants.PAGE_WELCOME);
            return;
        }

        GameState gameState = (GameState) session.getAttribute(GameConstants.SESSION_GAME_STATE);
        Player player = (Player) session.getAttribute(GameConstants.SESSION_PLAYER);

        if (gameState == null || !gameState.isGameOver()) {
            resp.sendRedirect(req.getContextPath() + ControllerConstants.PAGE_GAME);
            return;
        }

        req.setAttribute(ControllerConstants.PARAMETER_GAME_STATE, gameState);
        req.setAttribute(ControllerConstants.PARAMETER_PLAYER, player);
        req.getRequestDispatcher(ControllerConstants.PAGE_RESULT + ControllerConstants.PAGE_EXTENSION).forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        HttpSession session = req.getSession(false);

        if (session == null) {
            resp.sendRedirect(req.getContextPath() + ControllerConstants.PAGE_WELCOME);
            return;
        }

        String action = req.getParameter(ControllerConstants.PARAMETER_ACTION);

        if (ControllerConstants.PARAMETER_RESTART.equals(action)) {
            sessionService.resetGame(session);
            resp.sendRedirect(req.getContextPath() + ControllerConstants.PAGE_GAME);
        } else {
            resp.sendRedirect(req.getContextPath() + ControllerConstants.PAGE_WELCOME);
        }
    }
}
