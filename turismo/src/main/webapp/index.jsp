<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport"
	content="width=device-width, initial-scale=1, shrink-to-fit=no">
<!--Lo hace responsivo -->

<link rel="stylesheet"
	href="https://maxcdn.bootstrapcdn.com/bootstrap/4.0.0/css/bootstrap.min.css"
	integrity="sha384-Gn5384xqQ1aoWXA+058RXPxPg6fy4IWvTNh0E263XmFcJlSAwiGgFAW/dAiS6JXm"
	crossorigin="anonymous">
<!-- Referencia hora de estilo Bootstrap 4 CSS -->

<%@ page import="java.io.File"%>
<title>Turismo UY - Iniciar Sesión</title>
<link rel="shortcut icon" href="assets/pacman-icon-15.png" />
<!-- referencia al CSS -->
<link rel="stylesheet" type="text/css" href="css/globalStyles.css">
<link rel="stylesheet" type="text/css" href="css/login.css">

</head>
<body>
	<%
	// La base y los fuentes estan en el workspace de eclipse, aca
	String catalinaBase = System.getProperty("catalina.base");
	System.out.println("Tomcat Base: " + catalinaBase);

	// El "work" de Tomcat está dentro de esa ruta
	String workDir = catalinaBase + File.separator + "work";
	System.out.println("Tomcat Work: " + workDir);
	%>

	<header>
		<h1 class="logo-header">Turismo UY</h1>
	</header>

	<main>
		<div class="container">
			<form action="index" method="POST">
				<div class="form-header">
					<h2>Turismo UY</h2>
					<p class="rounded">Log In</p>
				</div>

				<label for="inputNickname">Nickname</label> <input
					name="inputNickname" id="inputNickname" type="text" /> <label
					for="inputNickname">Contraseña</label> <input name="inputPassword"
					id="inputPassword" type="password" />

				<button type="submit">Iniciar Sesión</button>

				<div id="mensajeError" class="alert alert-danger mt-3" role="alert"
					style="display: ${error != null && not empty error ? 'block' : 'none'};">
					${error}</div>

				<div class="ingresarA">
					<a href="<%=request.getContextPath()%>/registrar-turista">¿Eres turista y no
						tienes cuenta? Ingrese aquí para registrar a un turista</a> <a
						href="<%=request.getContextPath()%>/registrar-proveedor">¿Eres
						proveedor, y no tienes cuenta? Ingrese aquí para registrar a un
						proveedor</a> <a href="<%=request.getContextPath()%>/home">¿Quieres
						ingresar como invitado?</a>
				</div>

			</form>
		</div>
	</main>
	<jsp:include page="templates/footer.jsp" />
</body>
</html>