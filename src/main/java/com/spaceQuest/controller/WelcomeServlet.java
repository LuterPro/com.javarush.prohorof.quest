package com.spaceQuest.controller;

import com.spaceQuest.service.GameSessionService;
import com.spaceQuest.util.ControllerConstants;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet(ControllerConstants.PAGE_WELCOME)
public class WelcomeServlet extends HttpServlet {
    private final GameSessionService sessionService = new GameSessionService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        req.getRequestDispatcher(ControllerConstants.PAGE_WELCOME + ControllerConstants.PAGE_EXTENSION).forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String playerName = req.getParameter(ControllerConstants.PARAMETER_PLAYER_NAME);

        if (playerName != null && !playerName.trim().isEmpty()) {
            HttpSession session = req.getSession();
            sessionService.initializeGame(session, playerName.trim());
            resp.sendRedirect(req.getContextPath() + ControllerConstants.PAGE_GAME);
        } else {
            req.setAttribute(ControllerConstants.PARAMETER_ERROR, ControllerConstants.MESSAGE_ERROR);
            req.getRequestDispatcher(ControllerConstants.PAGE_WELCOME + ControllerConstants.PAGE_EXTENSION).forward(req, resp);
        }
    }
}
