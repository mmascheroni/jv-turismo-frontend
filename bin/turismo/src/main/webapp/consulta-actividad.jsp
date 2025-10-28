<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Detalle de Actividad</title>
<link rel="shortcut icon" href="assets/pacman-icon-15.png" />
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<jsp:include page="templates/header.jsp" />
<main>
<div class="container mt-4">
    <h2>Detalle de Actividad</h2>

    <c:if test="${not empty actividad}">
        <ul class="list-group">
            <li class="list-group-item"><strong>Nombre:</strong> ${actividad.nombre}</li>
            <li class="list-group-item"><strong>Descripción:</strong> ${actividad.descripcion}</li>
            <li class="list-group-item"><strong>Duración:</strong> ${actividad.duracionHoras} horas</li>
            <li class="list-group-item"><strong>Costo por Turista:</strong> ${actividad.costoPorTurista}</li>
            <li class="list-group-item"><strong>Ciudad:</strong> ${actividad.ciudad}</li>
            <li class="list-group-item"><strong>Fecha de Alta:</strong> ${actividad.fechaAlta}</li>
            <li class="list-group-item"><strong>Estado:</strong> ${actividad.estado}</li>
        </ul>
    </c:if>

    <c:if test="${not empty error}">
        <div class="alert alert-danger mt-3">${error}</div>
    </c:if>

    <a href="consultar-actividades" class="btn btn-secondary mt-3">Volver al listado</a>
</div>

</main>
<jsp:include page="templates/footer.jsp" />
</body>
</html>
