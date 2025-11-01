<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.time.LocalDate"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt"%>
<!--<fmt:parseDate value="${fechaInscripcion}" pattern="yyyy-MM-dd"
	var="fecha" />-->
<fmt:parseDate
	value="${fechaInscripcion != null ? fechaInscripcion : ''}"
	pattern="yyyy-MM-dd" var="fecha" />


<%
if (session.getAttribute("estado_sesion") == null) {
	session.setAttribute("estado_sesion", false);
}
%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Turismo UY</title>
<link rel="shortcut icon" href="assets/pacman-icon-15.png" />
<link rel="stylesheet" type="text/css" href="css/globalStyles.css">
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
	rel="stylesheet">
<script
	src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
<script src="https://code.jquery.com/jquery-3.6.0.min.js"></script>
<script src="js/inscripcion.js"></script>

</head>
<body>
	<jsp:include page="templates/header.jsp" />
	<main>
		<!-- Mostrar mensaje de error si existe -->
		<c:if test="${not empty error}">
			<div class="alert alert-danger">${error}</div>
			<c:remove var="error" scope="request" />
		</c:if>
		<!-- Mostrar mensaje de éxito si existe -->
		<c:if test="${not empty mensaje}">
			<div class="alert alert-success">${mensaje}</div>
			<c:remove var="mensaje" scope="request" />
		</c:if>

		<div class="container my-5" style="max-width: 600px;">
			<!-- limita el ancho -->
			<h2 class="text-center mb-4">Inscripción a Salida Turística</h2>

			<form action="inscripcion-salida" method="POST"
				class="p-3 border rounded bg-light shadow-sm">

				<!-- Actividad -->
				<div class="mb-3">
					<label for="actividad" class="form-label">Actividad</label> <select
						id="actividad" name="actividad" class="form-select" required
						onchange="cargarSalidas()">
						<option value="">-- Seleccionar Actividad --</option>
						<c:forEach var="actividad" items="${actividades}">
							<option value="${actividad.nombre}">${actividad.nombre}
								- ${actividad.ciudad}</option>
						</c:forEach>
					</select>
				</div>

				<!-- Salida -->
				<div class="mb-3">
					<label for="salida" class="form-label">Salida</label> <select
						id="salida" name="salida" class="form-select" required>
						<!-- Opciones cargadas por AJAX -->
					</select>
				</div>
				
				<div class="mb-3">
					<label for="cantitadTuristas" class="form-label">Cantidad Turistas a Inscribir</label>
					<input type="number" class="form-control" id="cantidadTuristas" name="cantidadTuristas" min="1" placeholder="Ingrese cantidad a inscribir" required>
				</div>

				<!-- Turista -->
				<div class="mb-3">
					<label for="turistaNombre" class="form-label">Turista</label> <input
						type="text" id="turistaNombre" class="form-control"
						value="${sessionScope.usuario.nickname}" readonly /> <input
						type="hidden" id="turista" name="turista"
						value="${sessionScope.usuario.nickname}" />
				</div>

				<!-- Fecha -->
				<div class="mb-3">
					<label for="fechaInscripcionVisible" class="form-label">Fecha
						de Inscripción</label> <input type="text" id="fechaInscripcionVisible"
						class="form-control"
						value="<fmt:formatDate value='${fecha}' pattern='dd/MM/yyyy' />"
						readonly /> <input type="hidden" id="fechaInscripcion"
						name="fechaInscripcion" value="${fechaInscripcion}" />
				</div>

				<!-- Botón -->
				<div class="text-center">
					<button type="submit" id="btnInscribirse"
						class="btn btn-primary px-4">Inscribirse</button>
				</div>
			</form>
		</div>
	</main>
	<jsp:include page="templates/footer.jsp" />
</body>
</html>