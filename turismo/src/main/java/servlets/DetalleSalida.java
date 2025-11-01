package servlets;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import soap.actividadTuristica.ActividadTuristicaDto;
import soap.actividadTuristica.ActividadTuristicaException_Exception;
import soap.actividadTuristica.ActividadTuristicaService;
import soap.actividadTuristica.ActividadTuristicaServiceService;
import soap.salidaTuristica.SalidaTuristicaDto;
import soap.salidaTuristica.SalidaTuristicaException_Exception;
import soap.salidaTuristica.SalidaTuristicaService;
import soap.salidaTuristica.SalidaTuristicaServiceService;
import soap.usuario.UsuarioDto;
import soap.usuario.UsuarioException_Exception;
import soap.usuario.UsuarioService;
import soap.usuario.UsuarioService_Service;

/**
 * Servlet implementation class DetalleSalida
 */
@WebServlet("/detalle-salida")
public class DetalleSalida extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private SalidaTuristicaService salidaPort;
	private ActividadTuristicaService actividadPort;
	private UsuarioService usuarioPort;

	 @Override
    public void init() {
    	SalidaTuristicaServiceService salidadService = new SalidaTuristicaServiceService();
    	salidaPort = salidadService.getSalidaTuristicaServicePort();

    	ActividadTuristicaServiceService actividadService = new ActividadTuristicaServiceService();
    	actividadPort = actividadService.getActividadTuristicaServicePort();

    	UsuarioService_Service usuarioService = new UsuarioService_Service();
        usuarioPort = usuarioService.getUsuarioServicePort();
    }

    /**
     * @see HttpServlet#HttpServlet()
     */
    public DetalleSalida() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String nombreSalida = request.getParameter("salida");

        if (nombreSalida == null || nombreSalida.isEmpty()) {
            request.setAttribute("error", "No se recibió el nombre de la salida.");
            request.getRequestDispatcher("/detalle-salida.jsp").forward(request, response);
            return;
        }

        try {

            SalidaTuristicaDto salida = salidaPort.obtenerSalidaPorNombre(nombreSalida);

            if (salida == null) {
                request.setAttribute("error", "No se encontró la salida: " + nombreSalida);
            } else {
                request.setAttribute("salida", salida);
            }

            ActividadTuristicaDto actividad = actividadPort.obtenerActividadPorNombre(salida.getActividad());
            UsuarioDto proveedor = usuarioPort.obtenerUsuario(actividad.getProveedor());

            int totalInscriptos = salidaPort.totalInscriptos(nombreSalida);
            int cuposDisponibles = salidaPort.cantidadMaxTuristas(nombreSalida) - totalInscriptos;
            int porcentajeOcupacion = (int)((totalInscriptos * 100.0) / salida.getCantidadMaxTuristas());

            System.out.println("=== DETALLE SALIDA ===");
            System.out.println("Nombre: " + salida.getNombre());
            System.out.println("Total inscritos: " + totalInscriptos);
            System.out.println("Cupos disponibles: " + cuposDisponibles);
            System.out.println("Porcentaje ocupación: " + porcentajeOcupacion);
            System.out.println("======================");



            request.setAttribute("salida", salida);
            request.setAttribute("actividad", actividad);
            request.setAttribute("proveedor", proveedor);
            request.setAttribute("totalTuristasInscriptos", totalInscriptos);
            request.setAttribute("cuposDisponibles", cuposDisponibles);
            request.setAttribute("porcentajeOcupacion", porcentajeOcupacion);

        } catch (SalidaTuristicaException_Exception | ActividadTuristicaException_Exception | UsuarioException_Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error al obtener la salida: " + e.getMessage());
        }

        request.getRequestDispatcher("/detalle-salida.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
