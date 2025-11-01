<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Registrar Proveedor - Turismo UY</title>

    <link rel="shortcut icon" href="assets/pacman-icon-15.png" />

    <!-- Bootstrap 5 -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet"
          integrity="sha384-QWTKZyjpPEjISv5WaRU9OFeRpok6YctnYmDr5pNlyT2bRjXh0JMhjY6hW+ALEwIH"
          crossorigin="anonymous">
</head>
<body class="bg-light d-flex flex-column min-vh-100">

    <!-- Header -->
    <header class="bg-dark py-3 mb-4">
        <div class="container text-center">
            <h1 class="text-light mb-0">Turismo UY</h1>
        </div>
    </header>

    <!-- Main -->
    <main class="flex-grow-1 d-flex align-items-center py-5">
        <div class="container my-4">
            <div class="row justify-content-center">
                <div class="col-md-8 col-lg-6">
                    <div class="card shadow border-0">
                        <div class="card-body p-4">
                            <h2 class="text-center mb-3">Registrar Proveedor</h2>

                            <form action="registrar-proveedor" method="POST" class="needs-validation" novalidate>

                                <div class="row">
                                    <div class="col-md-6 mb-3">
                                        <label for="inputNickname" class="form-label">Nickname</label>
                                        <input type="text" class="form-control" id="inputNickname" name="inputNickname" required>
                                        <div class="invalid-feedback">Ingrese un nickname.</div>
                                    </div>

                                    <div class="col-md-6 mb-3">
                                        <label for="inputEmail" class="form-label">Email</label>
                                        <input type="email" class="form-control" id="inputEmail" name="inputEmail" required>
                                        <div class="invalid-feedback">Ingrese un email válido.</div>
                                    </div>
                                </div>

                                <div class="row">
                                    <div class="col-md-6 mb-3">
                                        <label for="inputNombre" class="form-label">Nombre</label>
                                        <input type="text" class="form-control" id="inputNombre" name="inputNombre" required>
                                        <div class="invalid-feedback">Ingrese su nombre.</div>
                                    </div>

                                    <div class="col-md-6 mb-3">
                                        <label for="inputApellido" class="form-label">Apellido</label>
                                        <input type="text" class="form-control" id="inputApellido" name="inputApellido" required>
                                        <div class="invalid-feedback">Ingrese su apellido.</div>
                                    </div>
                                </div>

                                <div class="mb-3">
                                    <label for="inputFechaNacimiento" class="form-label">Fecha de Nacimiento</label>
                                    <input type="date" class="form-control" id="inputFechaNacimiento" name="inputFechaNacimiento" required>
                                    <div class="invalid-feedback">Seleccione su fecha de nacimiento.</div>
                                </div>

                                <div class="row">
                                    <div class="col-md-6 mb-3">
                                        <label for="inputPassword" class="form-label">Contraseña</label>
                                        <input type="password" class="form-control" id="inputPassword" name="inputPassword" required>
                                        <div class="invalid-feedback">Ingrese una contraseña.</div>
                                    </div>

                                    <div class="col-md-6 mb-3">
                                        <label for="inputPasswordRepetida" class="form-label">Repetir Contraseña</label>
                                        <input type="password" class="form-control" id="inputPasswordRepetida" name="inputPasswordRepetida" required>
                                        <div class="invalid-feedback">Repita su contraseña.</div>
                                    </div>
                                </div>

                                <div class="mb-3">
                                    <label for="inputSitioWeb" class="form-label">Sitio Web (Opcional)</label>
                                    <input type="text" class="form-control" id="inputSitioWeb" name="inputSitioWeb">
                                </div>

                                <div class="mb-3">
                                    <label for="textareaDescripcion" class="form-label">Descripción (Opcional)</label>
                                    <textarea class="form-control" id="textareaDescripcion" name="textareaDescripcion" rows="4"></textarea>
                                </div>

                                <button type="submit" class="btn btn-success w-100 mt-2">Crear Cuenta</button>

                                <!-- ✅ Mensajes dinámicos -->
                                <c:if test="${not empty mensaje}">
                                    <div class="alert alert-success mt-3 mb-0" role="alert">
                                        ${mensaje}
                                    </div>
                                    <c:remove var="mensaje" scope="session"/>
                                </c:if>

                                <c:if test="${not empty error}">
                                    <div class="alert alert-danger mt-3 mb-0" role="alert">
                                        ${error}
                                    </div>
                                    <c:remove var="error" scope="session"/>
                                </c:if>
                            </form>

                            <!-- Enlaces adicionales -->
                            <div class="mt-4 text-center">
                                <a href="<%=request.getContextPath()%>/index" class="d-block mb-2 text-decoration-none">
                                    ¿Ya tienes una cuenta? <strong>Inicia sesión aquí</strong>
                                </a>
                                <a href="<%=request.getContextPath()%>/registrar-turista" class="d-block text-decoration-none">
                                    ¿Quieres registrar a un turista? <strong>Haz clic aquí</strong>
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

    <!-- Validación y ocultar alertas -->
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

        // Ocultar mensajes automáticamente
        document.addEventListener('DOMContentLoaded', () => {
            const alerts = document.querySelectorAll('.alert');
            alerts.forEach(alert => {
                setTimeout(() => {
                    alert.classList.add('fade');
                    setTimeout(() => alert.remove(), 500);
                }, 4000);
            });
        });
    </script>
</body>
</html>
