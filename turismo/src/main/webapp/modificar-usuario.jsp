<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Modificar Usuario</title>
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
		<div class="container mt-4 mb-4">
			<h2>Modificar Usuario</h2>

			<c:if test="${not empty usuario}">
				<form action="${pageContext.request.contextPath}/modificar-usuario"
					method="post">

					<div class="mb-3">
						<label class="form-label">Nickname</label> <input type="text"
							name="nickname" value="${usuario.nickname}" class="form-control"
							readonly>
					</div>

					<div class="mb-3">
						<label class="form-label">Email</label> <input type="text"
							name="email" value="${usuario.email}" class="form-control"
							readonly>
					</div>


					<div class="mb-3">
						<label class="form-label">Nombre</label> <input type="text"
							name="nombre" value="${usuario.nombre}" class="form-control">
					</div>

					<div class="mb-3">
						<label class="form-label">Apellido</label> <input type="text"
							name="apellido" value="${usuario.apellido}" class="form-control">
					</div>

					<div class="mb-3">
						<label class="form-label">Fecha de Nacimiento</label> <input
							type="date" name="fechaNac" value="${usuario.fechaNac}"
							class="form-control">
					</div>

					<div class="mb-3">
						<label class="form-label">Nueva Contraseña (opcional)</label> <input
							type="password" name="password" class="form-control"
							placeholder="Dejar en blanco si no desea cambiarla">
					</div>

					<c:if test="${usuarioMap[usuario.nickname] == 'Turista'}">
						<div class="mb-3">
							<label class="form-label">Nacionalidad</label> <input type="text"
								name="nacionalidad" value="${usuario.nacionalidad}"
								class="form-control">
						</div>
					</c:if>

					<c:if test="${usuarioMap[usuario.nickname] == 'Proveedor'}">
						<div class="mb-3">
							<label class="form-label">Sitio Web</label> <input type="text"
								name="sitioWeb" value="${usuario.linkSitioWeb}"
								class="form-control">
						</div>

						<div class="mb-3">
							<label class="form-label">Descripción</label>
							<textarea name="descripcion" class="form-control">${usuario.descripcionGeneral}</textarea>
						</div>
					</c:if>

					<button type="submit" class="btn btn-success">Guardar
						cambios</button>
					<a
						href="${pageContext.request.contextPath}/consulta-usuario?nickname=${usuario.nickname}"
						class="btn btn-secondary">Cancelar</a>
				</form>
			</c:if>

			<c:if test="${not empty error}">
				<div class="alert alert-danger mt-3">${error}</div>
			</c:if>
		</div>
	</main>
	<jsp:include page="templates/footer.jsp" />
</body>
</html>