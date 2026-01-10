<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Résultat du Quiz</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <div class="container">
        <h1>Résultat Final</h1>
        <p>Bravo ! Vous avez terminé le quiz.</p>
        
        <div class="score-box">
            Score : <%= request.getAttribute("scoreFinal") %> / <%= request.getAttribute("total") %>
        </div>

        <% 
            int score = (int) request.getAttribute("scoreFinal");
            int total = (int) request.getAttribute("total");
            double pourcentage = (total > 0) ? (double) score / total * 100 : 0;
            
            if(pourcentage >= 50) {
        %>
            <p style="color: green;">Félicitations, vous avez réussi !</p>
        <% } else { %>
            <p style="color: red;">Dommage, essayez encore !</p>
        <% } %>

        <br>
        <div class="menu">
            <a href="QuizServlet?action=jouer" class="btn">Recommencer</a>
            <a href="index.jsp" class="btn" style="background-color: #95a5a6;">Retour à l'accueil</a>
        </div>
    </div>
</body>
</html>