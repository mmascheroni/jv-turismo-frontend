package servlets;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import soap.actividadTuristica.ActividadTuristicaDto;
import soap.actividadTuristica.ActividadTuristicaService;
import soap.actividadTuristica.ActividadTuristicaServiceService;
import soap.salidaTuristica.SalidaTuristicaException_Exception;
import soap.salidaTuristica.SalidaTuristicaService;
import soap.salidaTuristica.SalidaTuristicaServiceService;
import soap.usuario.UsuarioDto;


/**
 * Servlet implementation class AltaSalida
 */
@WebServlet("/alta-salida")
public class AltaSalida extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private ActividadTuristicaService actividadPort;
	private SalidaTuristicaService salidaPort;

    @Override
    public void init() {
    	ActividadTuristicaServiceService actividadService = new ActividadTuristicaServiceService();
    	actividadPort = actividadService.getActividadTuristicaServicePort();

    	SalidaTuristicaServiceService salidadService = new SalidaTuristicaServiceService();
    	salidaPort = salidadService.getSalidaTuristicaServicePort();
    }
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AltaSalida() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("usuario") == null) {
            response.sendRedirect("home");
            return;
        }

        UsuarioDto usuario = (UsuarioDto) session.getAttribute("usuario");
        String nickname = usuario.getNickname();

		try {

			List<ActividadTuristicaDto> actividades = actividadPort.obtenerActividadesPorProveedor(nickname);
            //List<ActividadTuristica> actividades = actividadController.obtenerActividadesAceptadas();

            request.setAttribute("actividades", actividades);
            request.getRequestDispatcher("/alta-salida.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error al obtener las actividades.");
            request.getRequestDispatcher("/alta-salida.jsp").forward(request, response);
        }
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("usuario") == null) {
            response.sendRedirect("home");
            return;
        }

        UsuarioDto usuario = (UsuarioDto) session.getAttribute("usuario");
        String nickname = usuario.getNickname();

        try {
            List<ActividadTuristicaDto> actividades = actividadPort.obtenerActividadesPorProveedor(nickname);
            request.setAttribute("actividades", actividades);
        } catch (Exception e2) {
            e2.printStackTrace();
            request.setAttribute("error", "No se pudieron cargar las actividades.");
        }

		String nombreSalida = request.getParameter("nombre");
	    String lugar = request.getParameter("lugar");
	    String fechaStr = request.getParameter("fecha");
	    String horaStr = request.getParameter("hora");
	    String actividad = request.getParameter("actividad");
	    String maxTuristasStr = request.getParameter("turistamax");

	    try {
	        if (nombreSalida == null || nombreSalida.isEmpty() ||
	            lugar == null || lugar.isEmpty() ||
	            fechaStr == null || horaStr == null ||
	            actividad == null || actividad.isEmpty() ||
	            maxTuristasStr == null || maxTuristasStr.isEmpty()) {

	            request.setAttribute("error", "Todos los campos son obligatorios.");
	            request.getRequestDispatcher("/alta-salida.jsp").forward(request, response);
	            return;
	        }


	        java.time.LocalDate fecha = java.time.LocalDate.parse(fechaStr);
	        java.time.LocalTime hora = java.time.LocalTime.parse(horaStr);
	        int maxTuristas = Integer.parseInt(maxTuristasStr);

	        // Validar fecha y hora futuras
	        java.time.LocalDateTime fechaHora = java.time.LocalDateTime.of(fecha, hora);
	        if (fechaHora.isBefore(java.time.LocalDateTime.now())) {
	            request.setAttribute("error", "La fecha y hora deben ser futuras.");
	            request.getRequestDispatcher("/alta-salida.jsp").forward(request, response);
	            return;
	        }


	        salidaPort.guardarSalida(
	            nombreSalida,
	            maxTuristas,
	            fechaStr,
	            horaStr,
	            lugar,
	            actividad
	        );


	        request.setAttribute("mensaje", "Salida registrada con éxito.");


	        request.getRequestDispatcher("/alta-salida.jsp").forward(request, response);

	    } catch (SalidaTuristicaException_Exception e) {
	        e.printStackTrace();
	        request.setAttribute("error", "Error al registrar la salida: " + e.getMessage());


	        request.getRequestDispatcher("/alta-salida.jsp").forward(request, response);
	    }
	}

}
