
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <title>Liste des étudiants</title>

    <style>
        table {
            border-collapse: collapse;
            width: 50%;
        }

        th, td {
            border: 1px solid black;
            padding: 8px;
            text-align: left;
        }

        th {
            background-color: #f2f2f2;
        }
    </style>
</head>

<body>

    <h1>Student List</h1>
    <!-- 1. Afficher le nom reçu dans l'URL -->
<h2>Bienvenue ${param.name}</h2>

<!-- 2. Vérifier si le nom est absent -->
<c:if test="${empty param.name}">
    <p>Le nom n'est pas fourni !</p>
</c:if>

<!-- Afficher le nom avec c:out -->
<c:if test="${not empty param.name}">
    <p>Votre nom est : <c:out value="${param.name}" /></p>
</c:if>

<!-- 3. Afficher les nombres de 1 à 5 -->
<h3>Les nombres de 1 à 5 :</h3>
<c:forEach var="i" begin="1" end="5">
    <p><c:out value="${i}" /></p>
</c:forEach>

<!-- Utiliser c:set -->
<c:set var="message" value="Bienvenue dans Student Web !" />
<p><c:out value="${message}" /></p>

    

    <table>
        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Section</th>
            <th>Grade</th>
        </tr>

        <c:forEach var="s" items="${studentsList}">
            <tr>
                <td><c:out value="${s[0]}" /></td>
                <td><c:out value="${s[1]}" /></td>
                <td><c:out value="${s[2]}" /></td>
                <td><c:out value="${s[3]}" /></td>
            </tr>
        </c:forEach>

    </table>

</body>
</html>
