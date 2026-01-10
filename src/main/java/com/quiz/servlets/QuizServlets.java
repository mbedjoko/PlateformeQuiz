package com.quiz.servlets;

import java.io.IOException;
import java.util.ArrayList;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.quiz.models.Question;

@WebServlet("/QuizServlet")
public class QuizServlets extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private static ArrayList<Question> listeQuestions = new ArrayList<Question>();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null || "accueil".equals(action)) {
            request.getRequestDispatcher("index.jsp").forward(request, response);
        } else if ("jouer".equals(action)) {
            request.setAttribute("questions", listeQuestions);
            request.getRequestDispatcher("faireQuiz.jsp").forward(request, response);
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String action = request.getParameter("action");

        if ("corriger".equals(action)) {
        	int score = 0;
        	int total = listeQuestions.size();

        	for (int i = 0; i < total; i++) {
        	    String rep = request.getParameter("reponse_" + i);
        	    if (rep != null && Integer.parseInt(rep) == listeQuestions.get(i).getBonneReponse()) {
        	        score++;
        	    }
        	}

        	// Calculate with double to preserve decimals
        	double tempPourcent = (total > 0) ? ((double) score / total) * 100 : 0;
        	int pourcentageFinal = (int) Math.round(tempPourcent);

        	// Send to JSP
        	request.setAttribute("scoreFinal", score);
        	request.setAttribute("total", total);
        	request.setAttribute("pourcentageFinal", pourcentageFinal);

            request.getRequestDispatcher("resultat.jsp").forward(request, response);        }
    }
}