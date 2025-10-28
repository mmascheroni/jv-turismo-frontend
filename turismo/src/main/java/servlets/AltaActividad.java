package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import soap.actividadTuristica.ActividadTuristicaException_Exception;
import soap.actividadTuristica.ActividadTuristicaService;
import soap.actividadTuristica.ActividadTuristicaServiceService;
import soap.usuario.ProveedorDto;

import java.io.IOException;

/**
 * Servlet implementation class AltaActividad
 */
@WebServlet("/alta-actividad")
public class AltaActividad extends HttpServlet {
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
    public AltaActividad() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession(false);
	    if (session == null || !"proveedor".equals(session.getAttribute("tipo_usuario"))) {
	        response.sendRedirect(request.getContextPath() + "/home");
	        return;
	    }
		request.getRequestDispatcher("/alta-actividad.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession(false);
        if (session == null || !"proveedor".equals(session.getAttribute("tipo_usuario"))) {
            response.sendRedirect(request.getContextPath() + "/home");
            return;
        }
        
        String nombre = request.getParameter("nombre");
        String descripcion = request.getParameter("descripcion");
        String duracionStr = request.getParameter("duracion");
        String costoStr = request.getParameter("costo");
        String ciudad = request.getParameter("ciudad");

        if (nombre == null || nombre.isEmpty() ||
            descripcion == null || descripcion.isEmpty() ||
            duracionStr == null || duracionStr.isEmpty() ||
            costoStr == null || costoStr.isEmpty() ||
            ciudad == null || ciudad.isEmpty()) {

            request.setAttribute("error", "Todos los campos obligatorios deben completarse.");
            request.getRequestDispatcher("/alta-actividad.jsp").forward(request, response);
            return;
        }

        try {
            int duracion = Integer.parseInt(duracionStr);
            double costo = Double.parseDouble(costoStr);
            
            ProveedorDto proveedorDto = (ProveedorDto) session.getAttribute("usuario");
            String nicknameProveedor = proveedorDto.getNickname();


            actividadPort.guardarActividad(
                nombre,
                descripcion,
                duracion,
                costo,
                ciudad,
                nicknameProveedor
            );

            request.setAttribute("mensaje", "✅ Actividad registrada correctamente.");
        } catch (ActividadTuristicaException_Exception e) {
            request.setAttribute("error", e.getMessage());
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Duración y costo deben ser valores numéricos válidos.");
        }

        request.getRequestDispatcher("/alta-actividad.jsp").forward(request, response);
	}

}