package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import soap.salidaTuristica.SalidaTuristicaDto;
import soap.salidaTuristica.SalidaTuristicaException_Exception;
import soap.salidaTuristica.SalidaTuristicaService;
import soap.salidaTuristica.SalidaTuristicaServiceService;

import java.io.IOException;

/**
 * Servlet implementation class DetalleSalida
 */
@WebServlet("/detalle-salida")
public class DetalleSalida extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private SalidaTuristicaService salidaPort;

	 @Override
    public void init() {
    	SalidaTuristicaServiceService salidadService = new SalidaTuristicaServiceService();
    	salidaPort = salidadService.getSalidaTuristicaServicePort();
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
            
            // int totalInscriptos = salida.totalTuristasInscriptos();
            // int cuposDisponibles = salida.getCantidadMaxTuristas() - totalInscriptos;
            // int porcentajeOcupacion = (int)((totalInscriptos * 100.0) / salida.getCantidadMaxTuristas());
            
            //System.out.println("=== DETALLE SALIDA ===");
            //System.out.println("Nombre: " + salida.getNombre());
            //System.out.println("Total inscritos: " + totalInscriptos);
            //System.out.println("Cupos disponibles: " + cuposDisponibles);
            //System.out.println("Porcentaje ocupación: " + porcentajeOcupacion);
            //System.out.println("======================");

            

            request.setAttribute("salida", salida);
            request.setAttribute("totalTuristasInscriptos", 0);
            request.setAttribute("cuposDisponibles", 0);
            request.setAttribute("porcentajeOcupacion", 0);

        } catch (SalidaTuristicaException_Exception e) {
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
