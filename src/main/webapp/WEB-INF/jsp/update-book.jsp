<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Update Book</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 40px; }
        .form-group { margin-bottom: 15px; }
        label { display: block; margin-bottom: 5px; }
        input[type="text"], select { width: 100%; padding: 8px; border: 1px solid #ccc; border-radius: 4px; }
        .btn { background-color: #4CAF50; color: white; padding: 10px 15px; border: none; border-radius: 4px; cursor: pointer; }
        .error { color: red; }
    </style>
</head>
<body>
    <h2>Update Book</h2>
    <c:if test="${not empty error}">
        <p class="error">${error}</p>
    </c:if>
    <form action="/books/update/${book.id}" method="post">
        <div class="form-group">
            <label for="title">Book Title:</label>
            <input type="text" id="title" name="title" value="${book.title}" required>
        </div>
        <div class="form-group">
            <label for="authorId">Author:</label>
            <select id="authorId" name="authorId" required>
                <c:forEach var="author" items="${authors}">
                    <option value="${author.id}" ${author.id == book.author.id ? 'selected' : ''}>${author.name}</option>
                </c:forEach>
            </select>
        </div>
        <button type="submit" class="btn">Update</button>
        <a href="/books">Cancel</a>
    </form>
</body>
</html>