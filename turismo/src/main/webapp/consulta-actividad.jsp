<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Detalle de Actividad</title>
    <link rel="shortcut icon" href="assets/pacman-icon-15.png" />
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
    <jsp:include page="templates/header.jsp" />
    <main class="py-4">
        <div class="container-lg">
            <h2 class="text-center mb-4 text-primary fw-semibold">Detalle de Actividad</h2>

            <c:if test="${not empty actividad}">
                <div class="card shadow-sm rounded-3 border-0">
                    <div class="card-body">
                        <div class="row g-3">
                            <div class="col-md-6">
                                <p class="mb-2"><strong>Nombre:</strong> ${actividad.nombre}</p>
                                <p class="mb-2"><strong>Descripción:</strong> <span class="text-muted">${actividad.descripcion}</span></p>
                                <p class="mb-2"><strong>Duración:</strong> ${actividad.duracionHoras} horas</p>
                                <p class="mb-2"><strong>Costo por Turista:</strong> $ ${actividad.costoPorTurista}</p>
                            
                                <p class="mb-2"><strong>Ciudad:</strong> ${actividad.ciudad}</p>
                                <p class="mb-2"><strong>Fecha de Alta:</strong> ${actividad.fechaAlta}</p>
                                <p class="mb-2"><strong>Estado:</strong> 
                                    <span class="badge 
                                        <c:choose>
                                            <c:when test="${actividad.estado == 'Aceptada'}">bg-success</c:when>
                                            <c:when test="${actividad.estado == 'Rechazada'}">bg-danger</c:when>
                                            <c:otherwise>bg-secondary</c:otherwise>
                                        </c:choose>">
                                        ${actividad.estado}
                                    </span>
                                </p>
                            </div>
                        </div>
                    </div>
                </div>
            </c:if>

            <c:if test="${not empty error}">
                <div class="alert alert-danger mt-3 text-center shadow-sm">${error}</div>
            </c:if>

            <div class="text-center mt-4">
                <a href="consultar-actividades" class="btn btn-secondary px-4">← Volver al listado</a>
            </div>
        </div>
    </main>
    <jsp:include page="templates/footer.jsp" />
</body>
</html>
