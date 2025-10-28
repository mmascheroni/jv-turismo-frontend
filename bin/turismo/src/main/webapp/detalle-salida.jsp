<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Detalle de Salida Turística</title>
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
			<h2>Detalle de Salida Turística</h2>

			<c:if test="${not empty error}">
				<div class="alert alert-danger mt-3">
					<strong>Error:</strong> ${error}
				</div>
			</c:if>

			<c:if test="${not empty salida}">
				<div class="row">
					<div class="col-md-8">
						<div class="card">
							<div class="card-header">
								<h4 class="mb-0">${salida.nombre}</h4>
							</div>
							<div class="card-body">
								<div class="row">
									<div class="col-md-6">
										<h5>Información de la Salida</h5>
										<ul class="list-unstyled">
											<li><strong>Fecha:</strong> ${salida.fechaSalida}</li>
											<li><strong>Hora:</strong> ${salida.horaSalida}</li>
											<li><strong>Lugar:</strong> ${salida.lugarSalida}</li>
											<li><strong>Fecha de Alta:</strong> ${salida.fechaAlta}</li>
											<li><strong>Inscritos:</strong>
												${totalTuristasInscriptos}</li>
											<li><strong>Cupos Disponibles:</strong>
												${cuposDisponibles}</li>
											<li><strong>Porcentaje de Ocupación:</strong>
												${porcentajeOcupacion}%</li>
										</ul>
									</div>
								</div>
							</div>
						</div>

						<!-- Información de la Actividad Asociada -->
						<c:if test="${not empty salida.actividad}">
							<div class="card mt-4">
								<div class="card-header">
									<h5 class="mb-0">Actividad Asociada</h5>
								</div>
								<div class="card-body">
									<div class="row">
										<div class="col-md-6">
											<h6>${salida.actividad.nombre}</h6>
											<p class="text-muted">${salida.actividad.descripcion}</p>
											<ul class="list-unstyled">
												<li><strong>Duración:</strong>
													${salida.actividad.duracionHoras} horas</li>
												<li><strong>Costo por Turista:</strong>
													$${salida.actividad.costoPorTurista}</li>
												<li><strong>Ciudad:</strong> ${salida.actividad.ciudad}</li>
											</ul>
										</div>
										<div class="col-md-6">
											<c:if test="${not empty salida.actividad.proveedor}">
												<h6>Proveedor</h6>
												<ul class="list-unstyled">
													<li><strong>Nombre:</strong>
														${salida.actividad.proveedor.nombre}
														${salida.actividad.proveedor.apellido}</li>
													<li><strong>Nickname:</strong>
														${salida.actividad.proveedor.nickname}</li>
													<li><strong>Email:</strong>
														${salida.actividad.proveedor.email}</li>
												</ul>
											</c:if>
										</div>
									</div>
								</div>
							</div>
						</c:if>
					</div>
				</div>
			</c:if>

			<c:if test="${empty salida && empty error}">
				<div class="alert alert-warning">
					<strong>No se encontró información de la salida.</strong>
					<p>La salida solicitada no existe o no está disponible.</p>
				</div>
			</c:if>

			<a href="consulta-salida-turistica" class="btn btn-primary mt-2 mb-2">Volver
				a Consulta</a>
		</div>

		<script>
    // Auto-ocultar alertas después de 8 segundos
    document.querySelectorAll('.alert').forEach(div => {
        if (div.textContent.trim() !== '') {
            setTimeout(() => div.style.display = 'none', 8000);
        }
    });
</script>
	</main>
	<jsp:include page="templates/footer.jsp" />
</body>
</html>
