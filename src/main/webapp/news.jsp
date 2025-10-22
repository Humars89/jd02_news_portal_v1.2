<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Новости</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <header class="navbar navbar-expand-lg navbar-light bg-light">
        <div class="container-fluid">
            <a class="navbar-brand" href="/Controller/home">Новостной Портал</a>
            <div class="d-flex">
                <ul class="navbar-nav me-auto mb-2 mb-lg-0">
                    <c:choose>
                        <c:when test="${sessionScope.user == null}">
                            <li class="nav-item">
                                <a class="nav-link" href="/Controller/login">Войти</a>
                            </li>
                            <li class="nav-item">
                                <a class="nav-link" href="/Controller/register">Регистрация</a>
                            </li>
                        </c:when>
                        <c:otherwise>
                            <li class="nav-item">
                                <a class="nav-link" href="/logout">Выйти</a>
                            </li>
                        </c:otherwise>
                    </c:choose>
                    <li class="nav-item dropdown">
                        <a class="nav-link dropdown-toggle" href="#" id="navbarDropdown" role="button" data-bs-toggle="dropdown" aria-expanded="false">
                            Язык
                        </a>
                        <ul class="dropdown-menu" aria-labelledby="navbarDropdown">
                            <li><a class="dropdown-item" href="#">Русский</a></li>
                            <li><a class="dropdown-item" href="#">Английский</a></li>
                        </ul>
                    </li>
                </ul>
            </div>
        </div>
    </header>

    <main class="container mt-4">
        <h1 class="mb-4">Новости</h1>
        <a href="/Controller/news/edit?action=create" class="btn btn-primary mb-3">Добавить новость</a>
        <table class="table table-striped">
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Заголовок</th>
                    <th>Дата</th>
                    <th>Краткое описание</th>
                    <th>Действия</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="newsItem" items="${newsList}">
                    <tr>
                        <td>${newsItem.id}</td>
                        <td>${newsItem.title}</td>
                        <td>${newsItem.date}</td>
                        <td>${newsItem.brief}</td>
                        <td>
                            <a href="/Controller/news/view?id=${newsItem.id}" class="btn btn-info btn-sm">Просмотр</a>
                            <a href="/Controller/news/edit?id=${newsItem.id}" class="btn btn-warning btn-sm">Редактировать</a>
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </main>

    <footer class="bg-light text-center py-3 mt-4">
        <p>&copy; 2025 Новостной Портал. Все права защищены.</p>
    </footer>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
