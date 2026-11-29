package com.quiz.servlets;

import java.io.IOException;
import java.util.ArrayList;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import com.quiz.models.Question;

@WebServlet("/QuizServlet")
public class QuizServlets extends HttpServlet {
    private static final long serialVersionUID = 1L;
    // In-memory storage: questions are lost when the server restarts.
    private static final ArrayList<Question> listeQuestions = new ArrayList<Question>();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null || "accueil".equals(action)) {
            request.getRequestDispatcher("index.jsp").forward(request, response);
        } else if ("jouer".equals(action)) {
            request.setAttribute("questions", listeQuestions);
            request.getRequestDispatcher("faireQuiz.jsp").forward(request, response);
        } else if ("liste".equals(action)) {
            request.setAttribute("listeQuestions", listeQuestions);
            request.getRequestDispatcher("listeQuestions.jsp").forward(request, response);
        } else if ("supprimer".equals(action)) {
            synchronized (listeQuestions) {
                int id = parseIntOrDefault(request.getParameter("id"), -1);
                if (id >= 0 && id < listeQuestions.size()) {
                    listeQuestions.remove(id);
                }
            }
            response.sendRedirect("QuizServlet?action=liste");
        } else {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Action inconnue : " + action);
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");

        if ("ajouter".equals(action)) {
            String intitule = request.getParameter("intitule");
            int bonne = parseIntOrDefault(request.getParameter("bonneReponse"), -1);
            if (isBlank(intitule) || bonne < 0 || bonne > 3) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Question invalide");
                return;
            }
            String[] opts = new String[4];
            for (int i = 0; i < 4; i++) {
                opts[i] = request.getParameter("opt" + i);
                if (isBlank(opts[i])) {
                    response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Option manquante");
                    return;
                }
            }
            synchronized (listeQuestions) {
                listeQuestions.add(new Question(intitule.trim(), opts[0], opts[1], opts[2], opts[3], bonne));
            }
            response.sendRedirect("QuizServlet?action=liste");
        } else if ("corriger".equals(action)) {
            int score = 0;
            int total = listeQuestions.size();

            for (int i = 0; i < total; i++) {
                int rep = parseIntOrDefault(request.getParameter("reponse_" + i), -1);
                if (rep == listeQuestions.get(i).getIndexBonneReponse()) {
                    score++;
                }
            }

            int pourcentageFinal = (total > 0) ? (int) Math.round(((double) score / total) * 100) : 0;

            request.setAttribute("scoreFinal", score);
            request.setAttribute("total", total);
            request.setAttribute("pourcentageFinal", pourcentageFinal);
            request.getRequestDispatcher("resultat.jsp").forward(request, response);
        } else {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Action inconnue : " + action);
        }
    }

    private static int parseIntOrDefault(String value, int fallback) {
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException e) {
            return fallback;
        }
    }

    private static boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }
}
