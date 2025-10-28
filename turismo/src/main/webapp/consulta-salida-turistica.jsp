<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Consulta de Salidas Turísticas</title>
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
		<div class="container mt-5">
			<h2>Consulta de Salidas Turísticas</h2>
			<p class="text-muted">Seleccione una actividad confirmada para
				ver sus salidas disponibles.</p>

			<c:if test="${not empty error}">
				<div class="alert alert-danger mt-3">
					<strong>Error:</strong> ${error}
				</div>
			</c:if>

			<c:choose>
				<c:when test="${paso == '1'}">
					<!-- Paso 1: Selección de Actividad -->
					<div class="card">
						<div class="card-header">
							<h4 class="mb-0">Paso 1: Seleccione una Actividad Confirmada</h4>
						</div>
						<div class="card-body">
							<c:choose>
								<c:when test="${not empty actividades}">
									<form action="consulta-salida-turistica" method="get">
										<input type="hidden" name="accion" value="salidas">
										<div class="mb-3">
											<label for="actividad" class="form-label">Actividades
												Disponibles:</label> <select class="form-select" id="actividad"
												name="actividad" required>
												<option value="">-- Seleccione una actividad --</option>
												<c:forEach var="actividad" items="${actividades}">
													<option value="${actividad.nombre}">
														${actividad.nombre} - ${actividad.ciudad}
														($${actividad.costoPorTurista})</option>
												</c:forEach>
											</select>
										</div>
										<button type="submit" class="btn btn-primary">Ver
											Salidas</button>
									</form>
								</c:when>
								<c:otherwise>
									<div class="alert alert-info">
										<strong>No hay actividades confirmadas disponibles.</strong>
										<p>No se encontraron actividades con estado "Confirmada"
											en el sistema.</p>
									</div>
								</c:otherwise>
							</c:choose>
						</div>
					</div>
				</c:when>

				<c:when test="${paso == '2'}">
					<!-- Paso 2: Selección de Salida -->
					<div class="card">
						<div class="card-header">
							<h4 class="mb-0">Paso 2: Seleccione una Salida</h4>
							<small class="text-muted">Actividad: ${actividad.nombre}</small>
						</div>
						<div class="card-body">
							<c:choose>
								<c:when test="${not empty salidas}">
									<div class="row mb-3">
										<div class="col-md-6">
											<h5>Información de la Actividad:</h5>
											<ul class="list-unstyled">
												<li><strong>Descripción:</strong>
													${actividad.descripcion}</li>
												<li><strong>Duración:</strong>
													${actividad.duracionHoras} horas</li>
												<li><strong>Costo por Turista:</strong>
													$${actividad.costoPorTurista}</li>
												<li><strong>Ciudad:</strong> ${actividad.ciudad}</li>
											</ul>
										</div>
									</div>

									<form action="consulta-salida-turistica" method="get">
										<input type="hidden" name="accion" value="detalle"> <input
											type="hidden" name="actividad" value="${actividad.nombre}">
										<div class="mb-3">
											<label for="salida" class="form-label">Salidas
												Disponibles:</label> <select class="form-select" id="salida"
												name="salida" required>
												<option value="">-- Seleccione una salida --</option>
												<c:forEach var="salida" items="${salidas}">
													<option value="${salida.nombre}">${salida.nombre}
														- ${salida.fechaSalida} ${salida.horaSalida}</option>
												</c:forEach>
											</select>
										</div>
										<div class="d-flex gap-2">
											<button type="submit" class="btn btn-primary">Ver
												Detalles</button>
											<a
												href="${pageContext.request.contextPath}/detalle-salida?salida=${salida.nombre}"
												class="btn btn-secondary">Volver</a>
										</div>
									</form>
								</c:when>
								<c:otherwise>
									<div class="alert alert-info">
										<strong>No hay salidas disponibles.</strong>
										<p>La actividad "${actividad.nombre}" no tiene salidas
											programadas.</p>
									</div>
									<a href="consulta-salida-turistica" class="btn btn-secondary">Volver</a>
								</c:otherwise>
							</c:choose>
						</div>
					</div>
				</c:when>
			</c:choose>
		</div>

		<script>
    // Auto-ocultar alertas después de 8 segundos
    document.querySelectorAll('.alert').forEach(div => {
        if (div.textContent.trim() === '') {
            div.style.display = 'none';
        } else {
            setTimeout(() => div.style.display = 'none', 8000);
        }
    });

    // Validación del formulario
    document.querySelectorAll('form').forEach(form => {
        form.addEventListener('submit', function(e) {
            const select = this.querySelector('select[required]');
            if (select && !select.value) {
                e.preventDefault();
                alert('Por favor seleccione una opción.');
                return false;
            }
        });
    });
</script>
	</main>
	<jsp:include page="templates/footer.jsp" />
</body>
</html>

