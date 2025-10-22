<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Новостной Портал</title>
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
        <h1 class="mb-4">Последние новости</h1>
        <div class="row">
            <div class="col-md-4 mb-4">
                <div class="card">
                    <img src="https://via.placeholder.com/300x200?text=News+Image+1" class="card-img-top" alt="News Image 1">
                    <div class="card-body">
                        <h5 class="card-title">Заголовок новости 1</h5>
                        <p class="card-text">Краткое описание первой новости. Это заглушка для демонстрации.</p>
                        <a href="/Controller/news/1" class="btn btn-primary">Посмотреть всю новость</a>
                    </div>
                </div>
            </div>
            <div class="col-md-4 mb-4">
                <div class="card">
                    <img src="https://via.placeholder.com/300x200?text=News+Image+2" class="card-img-top" alt="News Image 2">
                    <div class="card-body">
                        <h5 class="card-title">Заголовок новости 2</h5>
                        <p class="card-text">Краткое описание второй новости. Это заглушка для демонстрации.</p>
                        <a href="/Controller/news/2" class="btn btn-primary">Посмотреть всю новость</a>
                    </div>
                </div>
            </div>
            <div class="col-md-4 mb-4">
                <div class="card">
                    <img src="https://via.placeholder.com/300x200?text=News+Image+3" class="card-img-top" alt="News Image 3">
                    <div class="card-body">
                        <h5 class="card-title">Заголовок новости 3</h5>
                        <p class="card-text">Краткое описание третьей новости. Это заглушка для демонстрации.</p>
                        <a href="/Controller/news/3" class="btn btn-primary">Посмотреть всю новость</a>
                    </div>
                </div>
            </div>
        </div>
    </main>

    <footer class="bg-light text-center py-3 mt-4">
        <p>&copy; 2025 Новостной Портал. Все права защищены.</p>
    </footer>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
