<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Registrar Turista</title>
<link rel="shortcut icon" href="assets/pacman-icon-15.png" />

<link rel="stylesheet" type="text/css" href="css/globalStyles.css">
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
	rel="stylesheet">
<script
	src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
<link rel="stylesheet" type="text/css" href="css/globalStyles.css">
<link rel="stylesheet" type="text/css" href="css/login.css">

</head>
<body>
<body>
	<header>
		<h1 class="logo-header">Turismo UY</h1>
	</header>

	<main>
		<div class="container">
			<form action="registrar-turista" method="post">
				<div class="form-header">
					<h2>Turismo UY</h2>
					<p class="rounded">Registrar Turista</p>
				</div>

				<label for="inputNickname">Nickname</label> <input
					name="inputNickname" id="inputNickname" type="text" /> <label
					for="inputNombre">Nombre</label> <input name="inputNombre"
					id="inputNombre" type="text" /> <label for="inputApellido">Apellido</label>
				<input name="inputApellido" id="inputApellido" type="text" /> <label
					for="inputEmail">Email</label> <input name="inputEmail"
					id="inputEmail" type="text" /> <label for="inputFechaNacimiento">Fecha
					de Nacimiento</label> <input name="inputFechaNacimiento"
					id="inputFechaNacimiento" type="date" /> <label
					for="inputPassword">Contraseña</label> <input name="inputPassword"
					id="inputPassword" type="password" /> <label
					for="inputPasswordRepetida">Repetir contraseña</label> <input
					name="inputPasswordRepetida" id="inputPasswordRepetida"
					type="password" /> <label for="inputNacionalidad">Nacionalidad</label>
				<input name="inputNacionalidad" id="inputNacionalidad" type="text" />

				<button type="submit">Crear Cuenta</button>

				<div id="mensajeSuccess" class="alert alert-success mt-3"
					style="display: ${mensaje != null && not empty mensaje ? 'block' : 'none'};">
					${mensaje}</div>


				<div id="mensajeError" class="alert alert-danger mt-3" role="alert"
					style="display: ${error != null && not empty error ? 'block' : 'none'};">
					${error}</div>

				<div class="ingresarA">
					<a href="<%=request.getContextPath()%>/index">¿Ya tienes una
						cuenta? Ingrese aquí</a> <a
						href="<%=request.getContextPath()%>/registrar-proveedor">¿Quieres
						registrar a un proveedor? Ingrese aquí</a>
				</div>
			</form>
		</div>
	</main>
	<jsp:include page="templates/footer.jsp" />
</body>
</html>