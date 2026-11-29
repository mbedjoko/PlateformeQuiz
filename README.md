# PlateformeQuiz

A small quiz web application built with Java Servlets and JSP (Jakarta EE).

Create multiple-choice questions, take the quiz, and get your score as a percentage. The interface is in French.

## Features

- **Add a question**: a prompt, four options (A–D) and the correct answer
- **List and delete questions**
- **Take the quiz**: answer every question on one page
- **Results**: score and percentage, with a message based on your result

Questions are kept in memory, so they are lost when the server restarts.

## Tech stack

- Java 17, Jakarta Servlet 6 / JSP 3.1
- Maven (WAR packaging)
- Apache Tomcat 10.1+

## Run locally

```bash
mvn package
cp target/PlateformeQuiz.war $CATALINA_HOME/webapps/
$CATALINA_HOME/bin/startup.sh
```

Then open http://localhost:8080/PlateformeQuiz/.

In Eclipse you can also import the project as a Maven project and use **Run on Server** with Tomcat 10.1.

## Project structure

```
src/main/java/com/quiz/models/Question.java       question model
src/main/java/com/quiz/servlets/QuizServlets.java routes: add, list, delete, play, grade
src/main/webapp/*.jsp                             views
src/main/webapp/css/style.css                     styles
```
