<%@ page contentType="text/html;charset=UTF-8" language="java" %> <%@ taglib
prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
  <head>
    <title>Student Management</title>

    <style>
      body {
        font-family: Arial, sans-serif;
        margin: 30px;
        background: #f4f4f4;
      }

      h2 {
        text-align: center;
      }

      table {
        width: 100%;
        border-collapse: collapse;
        background: white;
      }

      th,
      td {
        padding: 12px;
        border: 1px solid #ddd;
        text-align: left;
      }

      th {
        background: #333;
        color: white;
      }

      .edit {
        background: blue;
        color: white;
        padding: 7px 12px;
        text-decoration: none;
        border-radius: 4px;
      }

      .delete {
        background: red;
        color: white;
        padding: 7px 12px;
        border: none;
        cursor: pointer;
        border-radius: 4px;
      }

      .success {
        color: green;
        text-align: center;
      }

      .actions {
        display: flex;
        align-items: center;
        gap: 10px;
      }
    </style>
  </head>

  <body>
    <h2>Student Management System</h2>

    <!-- Success messages -->

    <c:if test="${param.message == 'updated'}">
      <p class="success">Student updated successfully!</p>
    </c:if>

    <c:if test="${param.message == 'deleted'}">
      <p class="success">Student deleted successfully!</p>
    </c:if>

    <table>
      <tr>
        <th>ID</th>
        <th>Full Name</th>
        <th>Email</th>
        <th>Age</th>
        <th>Course</th>
        <th>Action</th>
      </tr>

      <!-- Display all students -->

      <c:forEach var="s" items="${students}">
        <tr>
          <td><c:out value="${s.student_id}" /></td>
          <td><c:out value="${s.full_name}" /></td>
          <td><c:out value="${s.email}" /></td>
          <td><c:out value="${s.age}" /></td>
          <td><c:out value="${s.course}" /></td>

          <td>
            <div class="actions">
              <!-- Edit: GET request -->

              <a
                class="edit"
                href="${pageContext.request.contextPath}/student-form?id=${s.student_id}"
              >
                Edit
              </a>

              <!-- Delete: POST request -->

              <form
                action="${pageContext.request.contextPath}/student-delete"
                method="post"
              >
                <input
                  type="hidden"
                  name="student_id"
                  value="${s.student_id}"
                />

                <button
                  class="delete"
                  type="submit"
                  onclick="
                    return confirm(
                      'Are you sure you want to delete this student?',
                    );
                  "
                >
                  Delete
                </button>
              </form>
            </div>
          </td>
        </tr>
      </c:forEach>

      <!-- If no students are available -->

      <c:if test="${empty students}">
        <tr>
          <td colspan="6">No students found.</td>
        </tr>
      </c:if>
    </table>
  </body>
</html>
