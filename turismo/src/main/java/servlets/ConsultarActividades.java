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
import java.util.List;


/**
 * Servlet implementation class ConsultarActividades
 */
@WebServlet("/consultar-actividades")
public class ConsultarActividades extends HttpServlet {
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
    public ConsultarActividades() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			 // Obtener el tipo de usuario desde la sesión
        	String tipoUsuario = (String) request.getSession().getAttribute("tipo_usuario");
            if ("proveedor".equals(tipoUsuario)){
            	System.out.println(tipoUsuario);
            	List<ActividadTuristicaDto> actividades = actividadPort.obtenerActividades(); //Si es proveedor
            	 request.setAttribute("actividades", actividades);
            }else{
            	 List<ActividadTuristicaDto> actividades = actividadPort.obtenerActividadesAceptadas(); //Si no es proveedor
            	 request.setAttribute("actividades", actividades);
            }
            
            request.getRequestDispatcher("/consultar-actividades.jsp").forward(request, response);

        } catch (ActividadTuristicaException_Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error al obtener las actividades.");
            request.getRequestDispatcher("/consultar-actividades.jsp").forward(request, response);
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
