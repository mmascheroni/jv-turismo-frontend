<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%
    if (session.getAttribute("estado_sesion") == null) {
        session.setAttribute("estado_sesion", false);
    }
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Listado de Actividades</title>
    <link rel="shortcut icon" href="assets/pacman-icon-15.png" />
    <link rel="stylesheet" href="css/globalStyles.css">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

    <style>
        tr[role="button"] {
            transition: background-color 0.2s ease-in-out;
        }

        tr[role="button"]:hover {
            background-color: #f8f9fa;
            cursor: pointer;
        }
    </style>
</head>
<body class="bg-light">
    <jsp:include page="templates/header.jsp" />

    <main class="py-4">
        <div class="container-lg">
            <h2 class="text-center mb-4 fw-semibold text-primary">Listado de Actividades Turísticas</h2>

            <c:choose>
                <c:when test="${empty actividades}">
                    <div class="alert alert-info text-center shadow-sm">
                        No hay actividades registradas actualmente.
                    </div>
                </c:when>

                <c:otherwise>
                    <div class="card shadow-sm">
                        <div class="card-body p-0">
                            <div class="table-responsive">
                                <table class="table table-hover table-striped align-middle mb-0">
                                    <thead class="table-dark">
                                        <tr>
                                            <th>Nombre</th>
                                            <th>Descripción</th>
                                            <th>Duración (hs)</th>
                                            <th>Costo</th>
                                            <th>Ciudad</th>
                                        </tr>
                                    </thead>
                                    <tbody class="table-group-divider">
                                        <c:forEach var="a" items="${actividades}">
                                            <tr role="button"
                                                onclick="window.location='${pageContext.request.contextPath}/consulta-actividad?nombre=${a.nombre}'">
                                                <td class="fw-semibold">${a.nombre}</td>
                                                <td class="text-truncate" style="max-width: 300px;">${a.descripcion}</td>
                                                <td>${a.duracionHoras}</td>
                                                <td>$ ${a.costoPorTurista}</td>
                                                <td>${a.ciudad}</td>
                                            </tr>
                                        </c:forEach>
                                    </tbody>
                                </table>
                            </div>
                        </div>
                    </div>
                </c:otherwise>
            </c:choose>

            <div class="text-center mt-4">
                <a href="home.jsp" class="btn btn-secondary px-4">
                    ← Volver
                </a>
            </div>
        </div>
    </main>

    <jsp:include page="templates/footer.jsp" />
</body>
</html>
