<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>


<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Alta de Actividad Turística</title>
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
			<h2>Alta de Actividad Turística</h2>
			<p class="text-muted">Complete los datos básicos de la actividad
				turística. El nombre debe ser único en la plataforma.</p>

			<c:if test="${not empty error}">
				<div class="alert alert-danger mt-3">
					<strong>Error:</strong> ${error}
					<c:if test="${error.contains('nombre')}">
						<br>
						<small>Puede modificar los datos de la actividad existente
							o cancelar la operación.</small>
					</c:if>
				</div>
			</c:if>
			<c:if test="${not empty mensaje}">
				<div class="alert alert-success mt-3">
					<strong>Éxito:</strong> ${mensaje} <br>
					<small>La actividad ha sido registrada con estado
						"Agregada" en la fecha actual.</small>
				</div>
			</c:if>

			<form action="alta-actividad" method="post" class="mt-4">
				<div class="mb-3">
					<label for="nombre" class="form-label">Nombre de la
						Actividad *</label> <input type="text" class="form-control" id="nombre"
						name="nombre" required>
				</div>

				<div class="mb-3">
					<label for="descripcion" class="form-label">Descripción *</label>
					<textarea class="form-control" id="descripcion" name="descripcion"
						rows="3" required></textarea>
				</div>

				<div class="mb-3">
					<label for="duracion" class="form-label">Duración (en
						horas) *</label> <input type="number" class="form-control" id="duracion"
						name="duracion" min="1" required>
				</div>

				<div class="mb-3">
					<label for="costo" class="form-label">Costo (en pesos
						uruguayos) *</label> <input type="number" class="form-control" id="costo"
						name="costo" min="0" step="0.01" required>
				</div>

				<div class="mb-3">
					<label for="ciudad" class="form-label">Ciudad *</label> <input
						type="text" class="form-control" id="ciudad" name="ciudad"
						required>
				</div>

				<div class="mb-3">
					<label for="imagen" class="form-label">Imagen (opcional)</label> <input
						type="url" class="form-control" id="imagen" name="imagen"
						placeholder="https://ejemplo.com/imagen.jpg">
					<div class="form-text">URL de la imagen de la actividad
						turística</div>
				</div>

				<div class="d-flex gap-2">
					<button type="submit" class="btn btn-primary mb-2">Registrar
						Actividad</button>
					<button type="button" class="btn btn-secondary mb-2"
						onclick="cancelarAlta()">Cancelar</button>
				</div>
			</form>
		</div>

		<script>
    
    function cancelarAlta() {
        if (confirm('¿Está seguro que desea cancelar el alta de la actividad? Los datos ingresados se perderán.')) {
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
        const descripcion = document.getElementById('descripcion').value.trim();
        const duracion = document.getElementById('duracion').value;
        const costo = document.getElementById('costo').value;
        const ciudad = document.getElementById('ciudad').value.trim();

        if (!nombre || !descripcion || !duracion || !costo || !ciudad) {
            e.preventDefault();
            alert('Por favor complete todos los campos obligatorios.');
            return false;
        }

        if (parseInt(duracion) <= 0) {
            e.preventDefault();
            alert('La duración debe ser mayor a 0 horas.');
            return false;
        }

        if (parseFloat(costo) < 0) {
            e.preventDefault();
            alert('El costo no puede ser negativo.');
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
</script>
	</main>
	<jsp:include page="templates/footer.jsp" />
</body>
</html>
