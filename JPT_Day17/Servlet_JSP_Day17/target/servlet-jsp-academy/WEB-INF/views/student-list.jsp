
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <title>Student List</title>

    <style>
        body {
            font-family: Arial;
            padding: 30px;
            background: #f2f2f2;
        }

        table {
            width: 100%;
            border-collapse: collapse;
            background: white;
        }

        th, td {
            padding: 12px;
            border: 1px solid #ddd;
            text-align: left;
        }

        th {
            background: #007bff;
            color: white;
        }

        .success {
            color: green;
            font-weight: bold;
        }
    </style>
</head>

<body>

    <h2>Academy Student List</h2>

    <c:if test="${not empty successMessage}">
        <p class="success">${successMessage}</p>
    </c:if>

    <a href="${pageContext.request.contextPath}/students/register">
        Register New Student
    </a>

    <br><br>

    <table>

        <tr>
            <th>ID</th>
            <th>Full Name</th>
            <th>Email</th>
            <th>Age</th>
            <th>Course</th>
        </tr>

        <c:forEach var="student" items="${students}">

            <tr>
                <td><c:out value="${student.student_id}"/></td>
                <td><c:out value="${student.full_name}"/></td>
                <td><c:out value="${student.email}"/></td>
                <td><c:out value="${student.age}"/></td>
                <td><c:out value="${student.course}"/></td>
            </tr>

        </c:forEach>

        <c:if test="${empty students}">
            <tr>
                <td colspan="5">No students registered yet.</td>
            </tr>
        </c:if>

    </table>

</body>
</html>
