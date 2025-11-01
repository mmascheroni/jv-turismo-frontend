package servlets;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import soap.actividadTuristica.ActividadTuristicaDto;
import soap.actividadTuristica.ActividadTuristicaException_Exception;
import soap.actividadTuristica.ActividadTuristicaService;
import soap.actividadTuristica.ActividadTuristicaServiceService;
import soap.inscripcion.InscripcionException_Exception;
import soap.inscripcion.InscripcionService;
import soap.inscripcion.InscripcionServiceService;
import soap.salidaTuristica.SalidaTuristicaDto;
import soap.salidaTuristica.SalidaTuristicaException_Exception;
import soap.salidaTuristica.SalidaTuristicaService;
import soap.salidaTuristica.SalidaTuristicaServiceService;


@WebServlet("/inscripcion-salida")
public class InscripcionSalida extends HttpServlet {
	private static final long serialVersionUID = 1L;

	private ActividadTuristicaService actividadPort;
    private SalidaTuristicaService salidaPort;
    private InscripcionService inscripcionPort;

    @Override
    public void init() {
        ActividadTuristicaServiceService actividadService = new ActividadTuristicaServiceService();
        actividadPort = actividadService.getActividadTuristicaServicePort();

        SalidaTuristicaServiceService salidaService = new SalidaTuristicaServiceService();
        salidaPort = salidaService.getSalidaTuristicaServicePort();

        InscripcionServiceService inscripcionService = new InscripcionServiceService();
        inscripcionPort = inscripcionService.getInscripcionServicePort();
    }


	public InscripcionSalida() {
		super();

	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    String fechaActual = LocalDate.now().toString(); // Obtiene la fecha en formato YYYY-MM-DD
	    String actividadNombre = request.getParameter("actividad");

	    // Trae datos de Actividades, se cargan en el <option> del JSP
	    List<ActividadTuristicaDto> actividades = cargarActividades(request);
	    List<SalidaTuristicaDto> salidas = new ArrayList<>();

	    // ----------------------------
	    // Petición AJAX: devolvemos las opciones de Salida en base a la Actividad seleccionada
	    // ----------------------------
	    if (actividadNombre != null && !actividadNombre.isEmpty()) {

	        response.setContentType("text/html");
	        response.setCharacterEncoding("UTF-8");

	        StringBuilder htmlResponse = new StringBuilder();
	        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

	        try {
	            // Trae datos de las Salidas para esa Actividad
	            salidas = salidaPort.obtenerSalidasPorActividad(actividadNombre);

	            System.out.println("NOMBRE DE LA ACTIVIDAD SELECCIONADA: " + actividadNombre); // Debug
	            System.out.println("NUMERO DE SALIDAS ENCONTRADAS: " + salidas.size()); // Debug

	            if (salidas.isEmpty()) {
	                // No hay salidas para la actividad seleccionada
	                htmlResponse.append("<option value='' disabled selected>No hay salidas para esa actividad</option>");
	            } else {
	            	 // **Agregar opción por defecto**
	                htmlResponse.append("<option value='' selected>-- Seleccionar Salida --</option>");
	                // Llenar el <option> de Salidas con todas las salidas disponibles
	                for (SalidaTuristicaDto salida : salidas) {

	                    htmlResponse.append("<option value='").append(salida.getNombre()).append("'>")
	                                .append(salida.getNombre()).append(" - ").append(salida.getFechaSalida())
	                                .append(" - Cupo: ").append(salida.getCantidadMaxTuristas())
	                                .append("</option>");
	                }
	            }

	        } catch (SalidaTuristicaException_Exception e) {
	            e.printStackTrace();
	            // Si hay error al obtener salidas, mostramos mensaje también
	            htmlResponse.append("<option value='' disabled selected>No hay salidas para esa actividad</option>");
	        }

	        // Enviar el HTML como respuesta AJAX
	        response.getWriter().write(htmlResponse.toString());
	        return; // Termina la ejecución aquí para la petición AJAX
	    }

	    // ----------------------------
	    // Carga inicial del JSP
	    // ----------------------------
	    request.setAttribute("actividades", actividades); // Pasa actividades al JSP
	    request.setAttribute("salidas", salidas); // Pasa salidas al JSP
	    request.setAttribute("fechaInscripcion", fechaActual); // Pone la fecha de inscripción en el request

	    // Redirige al JSP
	    request.getRequestDispatcher("/inscripcion-salida.jsp").forward(request, response);
	}


	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String cantidadStr = request.getParameter("cantidadTuristas");
		int cantidadTuristas = Integer.parseInt(cantidadStr);

		String salida = request.getParameter("salida");
		String turista = request.getParameter("turista");

		if (salida == null || salida.isEmpty() || turista == null || turista.isEmpty()) {
			request.setAttribute("error", "Todos los campos obligatorios deben completarse.");
			request.getRequestDispatcher("/inscripcion-salida.jsp").forward(request, response);
			return;
		}
		try {
			inscripcionPort.inscribirTurista(turista, salida, cantidadTuristas);
			request.setAttribute("mensaje", "✅ Inscripcion registrada correctamente.");

		} catch (InscripcionException_Exception e) {
			request.setAttribute("error", e.getMessage());

		}
		request.setAttribute("fechaInscripcion", LocalDate.now().toString());
		List<ActividadTuristicaDto> actividades = cargarActividades(request);
		request.setAttribute("actividades", actividades);
		request.getRequestDispatcher("/inscripcion-salida.jsp").forward(request, response);

	}

	private List<ActividadTuristicaDto> cargarActividades(HttpServletRequest request) {
		List<ActividadTuristicaDto> actividades = new ArrayList<>();
		try {
			actividades = actividadPort.obtenerActividadesAceptadas();
		} catch (ActividadTuristicaException_Exception e) {
			e.printStackTrace();
			request.setAttribute("error", "No se pudieron cargar las actividades: " + e.getMessage());
		}
		return actividades;
	}

}
