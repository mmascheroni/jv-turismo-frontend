<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%
if (session.getAttribute("estado_sesion") == null) {
	session.setAttribute("estado_sesion", false);
}
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Listado de Actividades</title>
<link rel="shortcut icon" href="assets/pacman-icon-15.png" />
<link rel="stylesheet" type="text/css" href="css/globalStyles.css">
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
	rel="stylesheet">
<script
	src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

<style>
tr:hover {
	background-color: #f5f5f5;
}
</style>
</head>
<body>
	<jsp:include page="templates/header.jsp" />
	<main>
		<div class="container mt-4">
			<h2>Listado de Actividades Turísticas</h2>

			<c:choose>
				<c:when test="${empty actividades}">
					<div class="alert alert-info">No hay actividades registradas.</div>
				</c:when>
				<c:otherwise>
					<table class="table table-striped table-hover mt-3">
						<thead class="table-dark">
							<tr>
								<th>Nombre</th>
								<th>Descripción</th>
								<th>Duración (hs)</th>
								<th>Costo por Turista</th>
								<th>Ciudad</th>
								<th>Fecha de Alta</th>
								<th>Estado</th>
							</tr>
						</thead>
						<tbody>
							<c:forEach var="a" items="${actividades}">
								<tr style="cursor: pointer;"
									onclick="window.location='${pageContext.request.contextPath}/consulta-actividad?nombre=${a.nombre}'">
									<td>${a.nombre}</td>
									<td>${a.descripcion}</td>
									<td>${a.duracionHoras}</td>
									<td>${a.costoPorTurista}</td>
									<td>${a.ciudad}</td>
									<td>${a.fechaAlta}</td>
									<td>${a.estado}</td>
								</tr>
							</c:forEach>
						</tbody>
					</table>
				</c:otherwise>
			</c:choose>

			<a href="home.jsp" class="btn btn-secondary mt-3">Volver</a>
		</div>
	</main>
	<jsp:include page="templates/footer.jsp" />
</body>
</html>
