package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import soap.actividadTuristica.ActividadTuristicaDto;
import soap.actividadTuristica.ActividadTuristicaException_Exception;
import soap.actividadTuristica.ActividadTuristicaService;
import soap.actividadTuristica.ActividadTuristicaServiceService;

import java.io.IOException;

/**
 * Servlet implementation class ConsultaActividad
 */
@WebServlet("/consulta-actividad")
public class ConsultaActividad extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	private ActividadTuristicaService actividadPort;
	
	 @Override
    public void init() {
	 	ActividadTuristicaServiceService actividadService = new ActividadTuristicaServiceService();
	 	actividadPort = actividadService.getActividadTuristicaServicePort();
    }
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ConsultaActividad() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String nombre = request.getParameter("nombre");
		
		try {
            ActividadTuristicaDto actividad = actividadPort.obtenerActividadPorNombre(nombre);

            if (actividad == null) {
                request.setAttribute("error", "No se encontró la actividad.");
            } else {
                request.setAttribute("actividad", actividad);
            }

            request.getRequestDispatcher("/consulta-actividad.jsp").forward(request, response);

        } catch (ActividadTuristicaException_Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error al consultar la actividad.");
            request.getRequestDispatcher("/consulta-actividad.jsp").forward(request, response);
        }

	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
