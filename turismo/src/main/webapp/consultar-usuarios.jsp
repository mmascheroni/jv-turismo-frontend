<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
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
<title>Listado de Usuarios</title>
<link rel="shortcut icon" href="assets/pacman-icon-15.png" />
<link rel="stylesheet" type="text/css" href="css/globalStyles.css">
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
	rel="stylesheet">
<script
	src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</head>

<body class="bg-light">
	<jsp:include page="templates/header.jsp" />
	<main class="py-4">
		<div class="container">
			<h2 class="text-center mb-4">Listado de Usuarios</h2>

			<c:choose>
				<c:when test="${empty usuarios}">
					<div class="alert alert-info text-center shadow-sm">No hay usuarios registrados.</div>
				</c:when>
				<c:otherwise>
					<!-- Contenedor responsivo -->
					<div class="table-responsive shadow-sm rounded-3">
						<table class="table table-hover table-striped align-middle text-center mb-0">
							<thead class="table-dark">
								<tr>
									<th scope="col">Nickname</th>
									<th scope="col">Nombre</th>
									<th scope="col">Apellido</th>
									<th scope="col">Email</th>
								</tr>
							</thead>
							<tbody class="table-group-divider">
								<c:forEach var="u" items="${usuarios}">
									<tr role="button" 
										class="text-nowrap"
										onclick="window.location='${pageContext.request.contextPath}/consulta-usuario?nickname=${u.nickname}'">
										<td>${u.nickname}</td>
										<td>${u.nombre}</td>
										<td>${u.apellido}</td>
										<td>${u.email}</td>
									</tr>
								</c:forEach>
							</tbody>
						</table>
					</div>
				</c:otherwise>
			</c:choose>

			<div class="text-center mt-4">
				<a href="home.jsp" class="btn btn-secondary px-4"> ← Volver</a>
			</div>
		</div>
	</main>
	<jsp:include page="templates/footer.jsp" />
</body>
</html>
