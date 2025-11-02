<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Consulta de Usuario</title>
    <link rel="shortcut icon" href="assets/pacman-icon-15.png" />
    <link rel="stylesheet" href="css/globalStyles.css">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
    <style>
        tr[role="button"]:hover {
            background-color: #f8f9fa;
            cursor: pointer;
        }
    </style>
</head>
<body class="bg-light">
    <jsp:include page="templates/header.jsp" />

    <main class="py-4">
        <div class="container">
            <h2 class="text-center mb-4 fw-semibold text-primary">Detalles del Usuario</h2>

           
            <c:if test="${not empty usuario}">
                <div class="card shadow-sm mb-4">
                    <div class="card-body">
                        <ul class="list-group list-group-flush">
                            <li class="list-group-item"><strong>Nickname:</strong> ${usuario.nickname}</li>
                            <li class="list-group-item"><strong>Nombre:</strong> ${usuario.nombre}</li>
                            <li class="list-group-item"><strong>Apellido:</strong> ${usuario.apellido}</li>
                            <li class="list-group-item"><strong>Email:</strong> ${usuario.email}</li>
                            <li class="list-group-item"><strong>Fecha de nacimiento:</strong> ${usuario.fechaNac}</li>

                            <c:if test="${usuarioMap[usuario.nickname] == 'Turista'}">
                                <li class="list-group-item"><strong>Nacionalidad:</strong> ${usuario.nacionalidad}</li>
                            </c:if>

                            <c:if test="${usuarioMap[usuario.nickname] == 'Proveedor'}">
                                <li class="list-group-item"><strong>Sitio Web:</strong> ${usuario.linkSitioWeb}</li>
                                <li class="list-group-item"><strong>Descripción:</strong> ${usuario.descripcionGeneral}</li>
                            </c:if>
                        </ul>

                        <div class="d-flex flex-wrap gap-2 mt-3">
                            <a href="consultar-usuarios" class="btn btn-secondary">← Volver al listado</a>
                            <c:if test="${sessionScope.usuario.nickname == usuario.nickname}">
                                <a href="${pageContext.request.contextPath}/modificar-usuario?nickname=${usuario.nickname}"
                                   class="btn btn-primary">Modificar usuario</a>
                            </c:if>
                        </div>
                    </div>
                </div>
            </c:if>

            
            <c:if test="${not empty error}">
                <div class="alert alert-danger mt-3">${error}</div>
            </c:if>

          
            <c:if test="${usuarioMap[usuario.nickname] == 'Proveedor'}">
                <section class="pt-3">
                    <h4 class="mb-3 text-secondary fw-semibold">Actividades Turísticas</h4>

                    <c:if test="${not empty mensajeActividades}">
                        <div class="alert alert-info">${mensajeActividades}</div>
                    </c:if>

                    <c:if test="${not empty actividadesProveedor}">
                        <div class="table-responsive shadow-sm rounded-3">
                            <table class="table table-hover table-striped align-middle text-center mb-0">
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
                                <tbody class="table-group-divider">
                                    <c:set var="hayActividadesVisibles" value="false" />

                                    <c:forEach var="a" items="${actividadesProveedor}">
                                        <c:choose>
                                            <c:when test="${sessionScope.usuario.nickname == usuario.nickname || a.estado == 'Aceptada'}">
                                                <tr role="button"
                                                    onclick="window.location='${pageContext.request.contextPath}/consulta-actividad?nombre=${a.nombre}'">
                                                    <td>${a.nombre}</td>
                                                    <td>${a.descripcion}</td>
                                                    <td>${a.duracionHoras} hs</td>
                                                    <td>$ ${a.costoPorTurista}</td>
                                                    <td>${a.ciudad}</td>
                                                    <td>${a.fechaAlta}</td>
                                                    <td>${a.estado}</td>
                                                </tr>
                                                <c:set var="hayActividadesVisibles" value="true" />
                                            </c:when>
                                        </c:choose>
                                    </c:forEach>

                                    <c:if test="${!hayActividadesVisibles}">
                                        <tr>
                                            <td colspan="7" class="text-center text-muted py-3">
                                                No hay actividades disponibles para mostrar.
                                            </td>
                                        </tr>
                                    </c:if>
                                </tbody>
                            </table>
                        </div>
                    </c:if>
                </section>
            </c:if>
            
            
            <c:if test="${usuarioMap[usuario.nickname] == 'Turista'}">
			    <section class="pt-3">
			        <h4 class="mb-3 text-secondary fw-semibold">Salidas en las que está inscripto</h4>
			
			        <c:if test="${not empty mensajeInscripcionSalidas}">
			            <div class="alert alert-info">${mensajeInscripcionSalidas}</div>
			        </c:if>
			
			        <c:if test="${not empty inscripcionSalidasTurista}">
			            <div class="table-responsive shadow-sm rounded-3">
			                <table class="table table-hover table-striped align-middle text-center mb-0">
			                    <thead class="table-dark">
			                        <tr>
			                            <th>Salida</th>
			                            <th>Fecha de Salida</th>
			                            <th>Lugar</th>
			
			                           
			                            <c:if test="${sessionScope.usuario.nickname == usuario.nickname}">
			                                <th>Fecha de Inscripción</th>
			                                <th>Cantidad Turistas</th>
			                                <th>Costo Total</th>
			                            </c:if>
			                        </tr>
			                    </thead>
			                    <tbody class="table-group-divider">
			                        <c:forEach var="item" items="${inscripcionSalidasTurista}">
			                            <tr role="button"
			                                onclick="window.location='${pageContext.request.contextPath}/detalle-salida?salida=${item.salida.nombre}'">
			                                <td>${item.salida.nombre}</td>
			                                <td>${item.salida.fechaSalida}</td>
			                                <td>${item.salida.lugarSalida}</td>
			
			                                
			                                <c:if test="${sessionScope.usuario.nickname == usuario.nickname}">
			                                    <td>${item.inscripcion.fechaInscripcion}</td>
			                                    <td>${item.inscripcion.cantTuristas}</td>
			                                    <td>$ ${item.inscripcion.costo}</td>
			                                </c:if>
			                            </tr>
			                        </c:forEach>
			                    </tbody>
			                </table>
			            </div>
			        </c:if>
			
			    </section>
			</c:if>


        </div>
    </main>

    <jsp:include page="templates/footer.jsp" />
</body>
</html>
