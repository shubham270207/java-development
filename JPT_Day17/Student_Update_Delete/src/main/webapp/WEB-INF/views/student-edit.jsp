<%@ page contentType="text/html;charset=UTF-8" language="java" %> <%@ taglib
prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
  <head>
    <title>Update Student</title>

    <style>
      body {
        font-family: Arial, sans-serif;
        background: #f4f4f4;
        margin: 40px;
      }

      .container {
        background: white;
        padding: 25px;
        width: 350px;
        margin: auto;
        border-radius: 8px;
      }

      input {
        width: 100%;
        padding: 9px;
        margin: 8px 0 15px;
        box-sizing: border-box;
      }

      button {
        background: green;
        color: white;
        padding: 10px 20px;
        border: none;
        cursor: pointer;
        border-radius: 4px;
      }

      .back {
        display: inline-block;
        margin-top: 15px;
        color: blue;
      }

      .error {
        color: red;
      }
    </style>
  </head>

  <body>
    <div class="container">
      <h2>Update Student Details</h2>

      <c:if test="${not empty error}">
        <p class="error">
          <c:out value="${error}" />
        </p>
      </c:if>

      <form
        action="${pageContext.request.contextPath}/student-update"
        method="post"
      >
        <input type="hidden" name="student_id" value="${student.student_id}" />

        <input
          type="text"
          name="full_name"
          value="${student.full_name}"
          required
        />

        <input type="email" name="email" value="${student.email}" required />

        <input type="number" name="age" value="${student.age}" required />

        <input type="text" name="course" value="${student.course}" required />

        <button type="submit">Update Student</button>
      </form>

      <a class="back" href="${pageContext.request.contextPath}/students">
        Back to Student List
      </a>
    </div>
  </body>
</html>
