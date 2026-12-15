<%@ page contentType="text/html;charset=UTF-8" language="java" %> <%@ taglib
prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
  <head>
    <title>Student Directory</title>

    <style>
      body {
        font-family: Arial, sans-serif;
        margin: 30px;
        background-color: #f4f4f4;
      }

      h2 {
        text-align: center;
      }

      .container {
        width: 85%;
        margin: auto;
        background: white;
        padding: 25px;
        border-radius: 8px;
      }

      input {
        padding: 10px;
        width: 250px;
      }

      button {
        padding: 10px 18px;
        background-color: #007bff;
        color: white;
        border: none;
        cursor: pointer;
      }

      table {
        width: 100%;
        border-collapse: collapse;
        margin-top: 25px;
      }

      th,
      td {
        padding: 12px;
        border: 1px solid #ddd;
        text-align: left;
      }

      th {
        background-color: #007bff;
        color: white;
      }

      .error {
        color: red;
      }
    </style>
  </head>

  <body>
    <div class="container">
      <h2>Student Directory</h2>

      <!-- Search Form -->
      <form action="${pageContext.request.contextPath}/students" method="GET">
        <input
          type="text"
          name="keyword"
          placeholder="Search by name or course"
          value="<c:out value='${keyword}'/>"
        />

        <button type="submit">Search</button>

        <a href="${pageContext.request.contextPath}/students"> View All </a>
      </form>

      <c:if test="${not empty error}">
        <p class="error">
          <c:out value="${error}" />
        </p>
      </c:if>

      <!-- Student Table -->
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
            <td>
              <c:out value="${student.student_id}" />
            </td>

            <td>
              <c:out value="${student.full_name}" />
            </td>

            <td>
              <c:out value="${student.email}" />
            </td>

            <td>
              <c:out value="${student.age}" />
            </td>

            <td>
              <c:out value="${student.course}" />
            </td>
          </tr>
        </c:forEach>

        <c:if test="${empty students and empty error}">
          <tr>
            <td colspan="5" style="text-align: center">No students found.</td>
          </tr>
        </c:if>
      </table>
    </div>
  </body>
</html>
