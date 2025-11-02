<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Home</title>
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
			<c:choose>
				<c:when
					test="${sessionScope.estado_sesion == 'logueado' && sessionScope.tipo_usuario == 'turista'}">
					<h3>Bienvenido turista: ${sessionScope.usuario.nickname}!</h3>
				</c:when>

				<c:when
					test="${sessionScope.estado_sesion == 'logueado' && sessionScope.tipo_usuario == 'proveedor'}">
					<h3>Bienvenido proveedor: ${sessionScope.usuario.nickname}!</h3>
				</c:when>

				<c:when test="${sessionScope.estado_sesion == 'invitado'}">
					<h3>Bienvenido visitante!</h3>
					<p>Puedes explorar nuestro sitio con algunas restricciones.</p>
				</c:when>

				<c:otherwise>
					<h3>Bienvenido!</h3>
					<p>
						<a href="index">Inicia sesión</a> o entra como invitado.
					</p>
				</c:otherwise>
			</c:choose>
		</div>
		<br><br><br><br>
		
        <div class="image-container text-center">
            <img src="<%= request.getContextPath() %>/assets/turismo.png" class="img-fluid w-100 vh-100 object-fit-cover" alt="Imagen de bienvenida" />
        </div>
	</main>
	<jsp:include page="templates/footer.jsp" />
</body>
</html>