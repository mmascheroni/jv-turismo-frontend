<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<%
    // Evita crear o modificar atributos si ya existe sesión válida
    if (session.getAttribute("estado_sesion") == null) {
        session.setAttribute("estado_sesion", "no logueado");
        session.setAttribute("tipo_usuario", "invitado");
    }
%>

<header>
    <nav class="navbar navbar-expand-lg navbar-light bg-light shadow-sm">
        <div class="container-fluid">
            <a class="navbar-brand fw-bold" href="${pageContext.request.contextPath}/home">Turismo UY <span><img src="<%= request.getContextPath() %>/assets/airplane.png" alt="Avion" /></span></a>

            <button class="navbar-toggler" type="button" data-bs-toggle="collapse" 
                    data-bs-target="#navbarSupportedContent" aria-controls="navbarSupportedContent" 
                    aria-expanded="false" aria-label="Toggle navigation">
                <span class="navbar-toggler-icon"></span>
            </button>

            <div class="collapse navbar-collapse" id="navbarSupportedContent">
                
                <ul class="navbar-nav me-auto mb-2 mb-lg-0">
                   
                    <li class="nav-item">
                        <a class="nav-link" href="${pageContext.request.contextPath}/home">Home</a>
                    </li>

                    
                    <c:choose>
                        
                        <c:when test="${sessionScope.estado_sesion == 'logueado'}">
                            <li class="nav-item dropdown">
                                <a class="nav-link dropdown-toggle" href="#" id="usuarioDropdown" role="button" 
                                   data-bs-toggle="dropdown" aria-expanded="false">
                                    Usuario
                                </a>
                                <ul class="dropdown-menu" aria-labelledby="usuarioDropdown">
                                    <li><a class="dropdown-item" href="${pageContext.request.contextPath}/consultar-usuarios">Consultar Usuario</a></li>
                                    <li><a class="dropdown-item" href="${pageContext.request.contextPath}/modificar-usuario?nickname=${sessionScope.usuario.nickname}">Modificar Usuario</a></li>
                                </ul>
                            </li>
                        </c:when>

                        
                        <c:otherwise>
                            <li class="nav-item dropdown">
                                <a class="nav-link dropdown-toggle" href="#" id="usuarioDropdown" role="button" 
                                   data-bs-toggle="dropdown" aria-expanded="false">
                                    Usuario
                                </a>
                                <ul class="dropdown-menu" aria-labelledby="usuarioDropdown">
                                    <li><a class="dropdown-item" href="${pageContext.request.contextPath}/consultar-usuarios">Consultar Usuario</a></li>
                                </ul>
                            </li>
                        </c:otherwise>
                    </c:choose>

                   
                    <li class="nav-item dropdown">
                        <a class="nav-link dropdown-toggle" href="#" id="actividadesDropdown" role="button"
                           data-bs-toggle="dropdown" aria-expanded="false">
                            Actividades Turísticas
                        </a>
                        <ul class="dropdown-menu" aria-labelledby="actividadesDropdown">
                            <li><a class="dropdown-item" href="${pageContext.request.contextPath}/consultar-actividades">Consultar Actividades</a></li>

                            
                            <c:if test="${sessionScope.tipo_usuario == 'proveedor'}">
                                <li><a class="dropdown-item" href="${pageContext.request.contextPath}/alta-actividad">Alta de Actividad</a></li>
                            </c:if>
                        </ul>
                    </li>
                    <li class="nav-item dropdown">
			                <a class="nav-link dropdown-toggle" href="#" id="inscripcionDropdown" role="button"
			                   data-bs-toggle="dropdown" aria-expanded="false">
			                    Salidas Turísticas
			                </a>
			                <ul class="dropdown-menu" aria-labelledby="inscripcionDropdown">
			                    <li><a class="dropdown-item" href="${pageContext.request.contextPath}/consulta-salida-turistica">Consultar Salidas Turísticas</a></li>
			                    <c:if test="${sessionScope.tipo_usuario == 'turista'}">
			                    	<li><a class="dropdown-item" href="${pageContext.request.contextPath}/inscripcion-salida">Inscripción a Salida Turística</a></li>
			                    </c:if>
			                    <c:if test="${sessionScope.tipo_usuario == 'proveedor'}">
			                    	<li><a class="dropdown-item" href="${pageContext.request.contextPath}/alta-salida">Alta de Salida Turística</a></li>
			                    </c:if>
			                    
			                </ul>
			        </li>
                    
                </ul>

                
                <ul class="navbar-nav ms-auto mb-2 mb-lg-0">
                    <c:choose>
                        <c:when test="${sessionScope.estado_sesion == 'logueado'}">
                            <li class="nav-item mt-2">
                                <span class="navbar-text me-3 fw-semibold">
                                    👋 Bienvenido, ${sessionScope.usuario.nickname}
                                </span>
                            </li>
                            <li class="nav-item">
                                <a class="nav-link text-danger" href="${pageContext.request.contextPath}/cerrar-sesion">Cerrar Sesión</a>
                            </li>
                        </c:when>
                        <c:otherwise>
                            <li class="nav-item">
                                <a class="nav-link" href="${pageContext.request.contextPath}/index">Iniciar Sesión</a>
                            </li>
                        </c:otherwise>
                    </c:choose>
                </ul>
            </div>
        </div>
    </nav>
</header>
