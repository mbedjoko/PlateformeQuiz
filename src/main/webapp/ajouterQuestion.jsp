<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Ajouter une Question</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <div class="container">
        <h2>Créer une nouvelle question</h2>
        <form action="QuizServlet" method="POST">
            <input type="hidden" name="action" value="ajouter">
            
            <label>Énoncé de la question :</label><br>
            <input type="text" name="intitule" required><br><br>

            <label>Options de réponse :</label><br>
            A: <input type="text" name="opt0" required> 
            <input type="radio" name="bonneReponse" value="0" checked> (Bonne)<br>
            B: <input type="text" name="opt1" required> 
            <input type="radio" name="bonneReponse" value="1"> (Bonne)<br>
            C: <input type="text" name="opt2" required> 
            <input type="radio" name="bonneReponse" value="2"> (Bonne)<br>
            D: <input type="text" name="opt3" required> 
            <input type="radio" name="bonneReponse" value="3"> (Bonne)<br><br>

            <button type="submit">Enregistrer la question</button>
            <a href="index.jsp">Retour</a>
        </form>
    </div>
</body>
</html>