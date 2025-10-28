<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Consulta de Usuario</title>
<link rel="shortcut icon" href="assets/pacman-icon-15.png" />
<link rel="stylesheet" type="text/css" href="css/globalStyles.css">
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
	rel="stylesheet">
<script
	src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</head>
<body>
	<jsp:include page="templates/header.jsp" />
	<main>
		<div class="container mt-4">
			<h2>Detalles del Usuario</h2>

			<c:if test="${not empty usuario}">
				<ul class="list-group">
					<li class="list-group-item"><strong>Nickname:</strong>
						${usuario.nickname}</li>
					<li class="list-group-item"><strong>Nombre:</strong>
						${usuario.nombre}</li>
					<li class="list-group-item"><strong>Apellido:</strong>
						${usuario.apellido}</li>
					<li class="list-group-item"><strong>Email:</strong>
						${usuario.email}</li>
					<li class="list-group-item"><strong>Fecha de
							nacimiento:</strong> ${usuario.fechaNac}</li>

					<c:if test="${usuarioMap[usuario.nickname] == 'Turista'}">
						<li class="list-group-item"><strong>Nacionalidad:</strong>
							${usuario.nacionalidad}</li>
					</c:if>

					<c:if test="${usuarioMap[usuario.nickname] == 'Proveedor'}">
						<li class="list-group-item"><strong>Sitio Web:</strong>
							${usuario.linkSitioWeb}</li>
						<li class="list-group-item"><strong>Descripción:</strong>
							${usuario.descripcionGeneral}</li>
					</c:if>
				</ul>

				<c:if test="${sessionScope.usuario.nickname == usuario.nickname}">
					<a
						href="${pageContext.request.contextPath}/modificar-usuario?nickname=${usuario.nickname}"
						class="btn btn-primary mt-3"> Modificar usuario </a>
				</c:if>
			</c:if>

			<c:if test="${not empty error}">
				<div class="alert alert-danger mt-3">${error}</div>
			</c:if>

			<!-- BLOQUE DE ACTIVIDADES DEL PROVEEDOR -->
			<c:if test="${usuarioMap[usuario.nickname] == 'Proveedor'}">
				<div class="mt-4">
					<h4>Actividades Turísticas</h4>

					<c:if test="${not empty mensajeActividades}">
						<div class="alert alert-info">${mensajeActividades}</div>
					</c:if>

					<c:if test="${not empty actividadesProveedor}">
						<table class="table table-bordered mt-2">
							<thead class="table-dark">
								<tr>
									<th>Nombre</th>
									<th>Descripción</th>
									<th>Duración</th>
									<th>Costo</th>
									<th>Ciudad</th>
									<th>Fecha de Alta</th>
									<th>Estado</th>
								</tr>
							</thead>
							<tbody>
								<c:set var="hayActividadesVisibles" value="false" />

								<c:forEach var="a" items="${actividadesProveedor}">

									<c:if
										test="${sessionScope.usuario.nickname == usuario.nickname}">
										<tr>
											<td>${a.nombre}</td>
											<td>${a.descripcion}</td>
											<td>${a.duracionHoras}</td>
											<td>${a.costoPorTurista}</td>
											<td>${a.ciudad}</td>
											<td>${a.fechaAlta}</td>
											<td>${a.estado}</td>
										</tr>
										<c:set var="hayActividadesVisibles" value="true" />
									</c:if>


									<c:if
										test="${sessionScope.usuario.nickname != usuario.nickname && a.estado == 'Aceptada'}">
										<tr>
											<td>${a.nombre}</td>
											<td>${a.descripcion}</td>
											<td>${a.duracionHoras}</td>
											<td>${a.costoPorTurista}</td>
											<td>${a.ciudad}</td>
											<td>${a.fechaAlta}</td>
											<td>${a.estado}</td>
										</tr>
										<c:set var="hayActividadesVisibles" value="true" />
									</c:if>
								</c:forEach>


								<c:if test="${!hayActividadesVisibles}">
									<tr>
										<td colspan="7" class="text-center text-muted">No hay
											actividades disponibles para mostrar.</td>
									</tr>
								</c:if>
							</tbody>
						</table>
					</c:if>
				</div>
			</c:if>

			<a href="consultar-usuarios" class="btn btn-secondary mt-2 mb-2">Volver
				al listado</a>
		</div>
	</main>
	<jsp:include page="templates/footer.jsp" />
</body>
</html>
