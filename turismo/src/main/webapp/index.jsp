<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Turismo UY - Iniciar Sesión</title>

    <link rel="shortcut icon" href="assets/pacman-icon-15.png" />

    <!-- Bootstrap 5 -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" 
          rel="stylesheet" 
          integrity="sha384-QWTKZyjpPEjISv5WaRU9OFeRpok6YctnYmDr5pNlyT2bRjXh0JMhjY6hW+ALEwIH" 
          crossorigin="anonymous">
</head>
<body class="bg-light d-flex flex-column min-vh-100">

    <!-- Encabezado -->
    <header class="bg-dark py-3 mb-4">
        <div class="container text-center">
            <h1 class="text-light mb-0">Turismo UY</h1>
        </div>
    </header>

    <!-- Contenido principal -->
    <main class="flex-fill">
        <div class="container">
            <div class="row justify-content-center">
                <div class="col-md-6 col-lg-4">
                    <div class="card shadow border-0">
                        <div class="card-body p-4">
                            <h2 class="text-center mb-3">Iniciar Sesión</h2>

                            <form action="index" method="POST" class="needs-validation" novalidate>
                                
                                <div class="mb-3">
                                    <label for="inputNickname" class="form-label">Nickname</label>
                                    <input type="text" class="form-control" id="inputNickname" name="inputNickname" required>
                                    <div class="invalid-feedback">Por favor ingresa tu nickname.</div>
                                </div>

                                <div class="mb-3">
                                    <label for="inputPassword" class="form-label">Contraseña</label>
                                    <input type="password" class="form-control" id="inputPassword" name="inputPassword" required>
                                    <div class="invalid-feedback">Por favor ingresa tu contraseña.</div>
                                </div>

                                <button type="submit" class="btn btn-primary w-100">Iniciar Sesión</button>

                                <!-- Mensaje de error -->
                                <c:if test="${not empty error}">
                                    <div class="alert alert-danger mt-3 mb-0" role="alert">
                                        ${error}
                                    </div>
                                    <!-- Se elimina el error después de mostrarlo -->
                                    <c:remove var="error" scope="session"/>
                                </c:if>
                            </form>

                            <!-- Enlaces adicionales -->
                            <div class="mt-4 text-center">
                                <a href="<%=request.getContextPath()%>/registrar-turista" class="d-block mb-2 text-decoration-none">
                                    ¿Eres turista y no tienes cuenta? <strong>Regístrate aquí</strong>
                                </a>
                                <a href="<%=request.getContextPath()%>/registrar-proveedor" class="d-block mb-2 text-decoration-none">
                                    ¿Eres proveedor y no tienes cuenta? <strong>Regístrate aquí</strong>
                                </a>
                                <a href="<%=request.getContextPath()%>/home" class="d-block text-decoration-none">
                                    <strong>Ingresar como invitado</strong>
                                </a>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </main>

    <!-- Footer -->
    <footer class="mt-auto py-3 bg-dark text-center text-light">
        <small>&copy; 2025 Turismo UY. Todos los derechos reservados.</small>
    </footer>

    <!-- Bootstrap JS -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js" 
            integrity="sha384-YvpcrYf0tY3lHB60NNkmXc5s9fDVZLESaAA55NDzOxhy9GkcIdslK1eN7N6jIeHz" 
            crossorigin="anonymous"></script>

    <!-- Validación de formularios Bootstrap -->
    <script>
        (() => {
            'use strict';
            const forms = document.querySelectorAll('.needs-validation');
            Array.from(forms).forEach(form => {
                form.addEventListener('submit', event => {
                    if (!form.checkValidity()) {
                        event.preventDefault();
                        event.stopPropagation();
                    }
                    form.classList.add('was-validated');
                }, false);
            });
        })();

        // Hace desaparecer el mensaje de error luego de unos segundos
        document.addEventListener('DOMContentLoaded', () => {
            const alert = document.querySelector('.alert-danger');
            if (alert) {
                setTimeout(() => {
                    alert.classList.add('fade');
                    setTimeout(() => alert.remove(), 500);
                }, 4000);
            }
        });
    </script>

</body>
</html>
