
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
    <title>Student Registration</title>

    <style>
        body {
            font-family: Arial;
            background: #f2f2f2;
            padding: 30px;
        }

        .container {
            width: 400px;
            margin: auto;
            background: white;
            padding: 25px;
            border-radius: 10px;
        }

        input, button {
            width: 100%;
            padding: 10px;
            margin: 8px 0;
            box-sizing: border-box;
        }

        button {
            background: #007bff;
            color: white;
            border: none;
            cursor: pointer;
        }

        .error {
            color: red;
        }
    </style>
</head>

<body>

<div class="container">

    <h2>Academy Student Registration</h2>

    <% if (request.getAttribute("error") != null) { %>
        <p class="error">
            <%= request.getAttribute("error") %>
        </p>
    <% } %>

    <form action="${pageContext.request.contextPath}/students/register"
          method="post">

        <label>Full Name:</label>
        <input type="text"
               name="full_name"
               value="${param.full_name}"
               required>

        <label>Email:</label>
        <input type="email"
               name="email"
               value="${param.email}"
               required>

        <label>Age:</label>
        <input type="number"
               name="age"
               min="15"
               max="60"
               value="${param.age}"
               required>

        <label>Course:</label>
        <input type="text"
               name="course"
               value="${param.course}"
               required>

        <button type="submit">Register Student</button>

    </form>

    <a href="${pageContext.request.contextPath}/students">
        View Student List
    </a>

</div>

</body>
</html>
