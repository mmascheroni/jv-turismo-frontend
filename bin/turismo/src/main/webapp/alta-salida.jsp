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
<title>Alta Salida</title>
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
			<h2>Alta de Salida</h2>
			<p class="text-muted">Complete los datos básicos de la salida
				turística. El nombre debe ser único en la plataforma.</p>


			<c:if test="${not empty error}">
				<div class="alert alert-danger mt-3">
					<strong>Error:</strong> ${error}
					<c:if test="${error.contains('nombre')}">
						<br>
						<small>Puede modificar los datos de la salida existente o
							cancelar la operación.</small>
					</c:if>
				</div>
			</c:if>
			<c:if test="${not empty mensaje}">
				<div class="alert alert-success mt-3">
					<strong>Éxito:</strong> ${mensaje} <br>
					<small>La salida ha sido registrada.</small>
				</div>
			</c:if>

			<form action="alta-salida" method="post" class="mt-4">
				<div class="mb-3">
					<label for="actividad" class="form-label">Seleccione una
						actividad *</label> <select class="form-select" id="actividad"
						name="actividad" required>
						<option value="">-- Seleccione una actividad --</option>
						<c:forEach var="actividad" items="${actividades}">
							<c:if test="${actividad.estado == 'Aceptada'}">
								<option value="${actividad.nombre}">
									${actividad.nombre} - ${actividad.ciudad}
									($${actividad.costoPorTurista})</option>
							</c:if>
						</c:forEach>
					</select>
				</div>
				<div class="mb-3">
					<label for="nombre" class="form-label">Nombre Salida *</label> <input
						type="text" class="form-control" id="nombre" name="nombre"
						required>
				</div>

				<div class="mb-3">
					<label for="fecha" class="form-label">Fecha *</label> <input
						type="date" class="form-control" id="fecha" name="fecha" required>
				</div>

				<div class="mb-3">
					<label for="hora" class="form-label">Hora *</label> <input
						type="time" class="form-control" id="hora" name="hora" required>
				</div>

				<div class="mb-3">
					<label for="turistamax" class="form-label">Cantidad Maxima
						de Turistas *</label> <input type="number" class="form-control"
						id="turistamax" name="turistamax" min="1" step="1" required>
				</div>

				<div class="mb-3">
					<label for="lugar" class="form-label">Lugar de Salida *</label> <input
						type="text" class="form-control" id="lugar" name="lugar" required>
				</div>


				<div class="d-flex gap-2">
					<button type="submit" class="btn btn-primary mb-2">Registrar
						Salida</button>
					<button type="button" class="btn btn-secondary mb-2"
						onclick="cancelarAlta()">Cancelar</button>
				</div>
			</form>
		</div>

		<script>
    
    function cancelarAlta() {
        if (confirm('¿Está seguro que desea cancelar el alta de la salida? Los datos ingresados se perderán.')) {
            window.location.href = 'home';
        }
    }

    document.getElementById('nombre').addEventListener('blur', function() {
        const nombre = this.value.trim();
        if (nombre.length > 0) {
            console.log('Verificando disponibilidad del nombre:', nombre);
        }
    });

    
    document.querySelector('form').addEventListener('submit', function(e) {
        const nombre = document.getElementById('nombre').value.trim();
        const fecha = document.getElementById('fecha').value.trim();
        const hora = document.getElementById('hora').value;
        const turistamax = document.getElementById('turistamax').value;
        const lugar = document.getElementById('lugar').value.trim();

        if (!nombre || !fecha || !hora || !turistamax || !lugar) {
            e.preventDefault();
            alert('Por favor complete todos los campos obligatorios.');
            return false;
        }
    });

    
    document.querySelectorAll('.alert').forEach(div => {
        if (div.textContent.trim() === '') {
            div.style.display = 'none';
        } else {
            setTimeout(() => div.style.display = 'none', 8000);
        }
    });
    
    document.querySelector('form').addEventListener('submit', function(e) {
        const fecha = document.getElementById('fecha').value;
        const hora = document.getElementById('hora').value;

        const fechaHora = new Date(`${fecha}T${hora}`);
        const ahora = new Date();

        if (fechaHora < ahora) {
            e.preventDefault();
            alert('La fecha y hora deben ser futuras.');
            return false;
        }
    });
</script>
	</main>
	<jsp:include page="templates/footer.jsp" />
</body>
</html>