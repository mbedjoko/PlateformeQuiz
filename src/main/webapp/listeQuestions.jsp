<%@ page import="java.util.ArrayList" %>
<%@ page import="com.quiz.models.Question" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Liste des Questions</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <div class="container">
        <h2>Toutes les questions</h2>
        <table border="1">
            <tr>
                <th>Question</th>
                <th>Action</th>
            </tr>
            <% 
                ArrayList<Question> liste = (ArrayList<Question>) request.getAttribute("listeQuestions");
                if (liste != null) {
                    for(int i=0; i < liste.size(); i++) {
            %>
            <tr>
                <td><%= liste.get(i).getIntitule() %></td>
                <td>
                    <a href="QuizServlet?action=supprimer&id=<%= i %>" onclick="return confirm('Supprimer ?')">Supprimer</a>
                </td>
            </tr>
            <% 
                    }
                } 
            %>
        </table>
        <br>
        <a href="index.jsp">Retour au menu</a>
    </div>
</body>
</html>