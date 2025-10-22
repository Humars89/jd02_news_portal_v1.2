<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${title}</title>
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
        <h1 class="mb-4">${title}</h1>
        <form action="/news/edit" method="post">
            <c:if test="${news != null}">
                <input type="hidden" name="id" value="${news.id}">
            </c:if>
            <div class="mb-3">
                <label for="title" class="form-label">Заголовок</label>
                <input type="text" class="form-control" id="title" name="title" value="${news.title}" required>
            </div>
            <div class="mb-3">
                <label for="brief" class="form-label">Краткое описание</label>
                <textarea class="form-control" id="brief" name="brief" rows="3" required>${news.brief}</textarea>
            </div>
            <div class="mb-3">
                <label for="content" class="form-label">Полный текст</label>
                <textarea class="form-control" id="content" name="content" rows="10" required>${news.content}</textarea>
            </div>
            <button type="submit" class="btn btn-primary">Сохранить</button>
            <a href="/Controller/news" class="btn btn-secondary">Отмена</a>
        </form>
    </main>

    <footer class="bg-light text-center py-3 mt-4">
        <p>&copy; 2025 Новостной Портал. Все права защищены.</p>
    </footer>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
