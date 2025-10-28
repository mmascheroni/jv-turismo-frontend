<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%
if (session.getAttribute("estado_sesion") == null) {
	// false = no logueado, true = logueado
	session.setAttribute("estado_sesion", false);
}
%>
<!DOCTYPE html>
<html>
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
			<h2>Listado de Usuarios</h2>

			<c:choose>
				<c:when test="${empty usuarios}">
					<div class="alert alert-info">No hay usuarios registrados.</div>
				</c:when>
				<c:otherwise>


					<table class="table table-striped table-hover mt-3">
						<thead class="table-dark">
							<tr>
								<th>Nickname</th>
								<th>Nombre</th>
								<th>Apellido</th>
								<th>Email</th>
								<th>Fecha de Nacimiento</th>
								<th>Nacionalidad</th>
								<th>Sitio Web</th>
								<th>Descripción</th>
							</tr>
						</thead>
						<tbody>
							<c:forEach var="u" items="${usuarios}">
								<tr style="cursor: pointer;"
									onclick="window.location='${pageContext.request.contextPath}/consulta-usuario?nickname=${u.nickname}'">
									<td>${u.nickname}</td>
									<td>${u.nombre}</td>
									<td>${u.apellido}</td>
									<td>${u.email}</td>
									<td>${u.fechaNac}</td>

									<c:if test="${usuariosMap[u.nickname] == 'Turista'}">
										<td>${u.nacionalidad}</td>
										<td></td>
										<td></td>
									</c:if>

									<c:if test="${usuariosMap[u.nickname] == 'Proveedor'}">
										<td></td>
										<td>${u.linkSitioWeb}</td>
										<td>${u.descripcionGeneral}</td>
									</c:if>
								</tr>
							</c:forEach>
						</tbody>
					</table>
				</c:otherwise>
			</c:choose>
		</div>
	</main>
	<jsp:include page="templates/footer.jsp" />
</body>
</html>