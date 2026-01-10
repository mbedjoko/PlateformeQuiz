<%@ page import="java.util.ArrayList" %>
<%@ page import="com.quiz.models.Question" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Passer le Quiz</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <div class="container">
        <h2>Répondez aux questions</h2>
        <form action="QuizServlet" method="POST">
            <input type="hidden" name="action" value="corriger">
            
            <% 
                ArrayList<Question> questions = (ArrayList<Question>) request.getAttribute("questions");
                if (questions == null || questions.isEmpty()) {
            %>
                <p>Aucune question disponible. <a href="ajouterQuestion.jsp">Créez-en une !</a></p>
            <% 
                } else {
                    for(int i=0; i < questions.size(); i++) {
                        Question q = questions.get(i);
            %>
                <div class="question-block" style="text-align: left; margin-bottom: 20px; border-bottom: 1px solid #eee;">
                    <p><strong><%= (i+1) %>. <%= q.getIntitule() %></strong></p>
                    <% for(int j=0; j < 4; j++) { %>
                        <input type="radio" name="reponse_<%= i %>" value="<%= j %>" required> 
                        <%= q.getOptions()[j] %><br>
                    <% } %>
                </div>
            <% 
                    }
            %>
                <button type="submit">Terminer et voir mon score</button>
            <% } %>
            <br><br>
            <a href="index.jsp">Abandonner</a>
        </form>
    </div>
</body>
</html>