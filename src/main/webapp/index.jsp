<%@page contentType="text/html" pageEncoding="UTF-8" %>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Электронная библиотека</title>
</head>
<body>
<div>
    <h3>Выберите книгу, которую хотите загрузить на сервер</h3>
    <form action="upload" method="post" enctype="multipart/form-data">
        <input type="file" name="book"/>
        <input type="submit" value="Загрузить"/>
    </form>

    <br>
    <h3>Скачать книгу</h3>
    <form action="download" method="get">
        <input type="text" name="book" placeholder="Название книги"/>
        <input type="submit" value="Скачать"/>
    </form>
</div>
</body>
</html>