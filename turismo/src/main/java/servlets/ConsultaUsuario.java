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
import soap.usuario.ProveedorDto;
import soap.usuario.TuristaDto;
import soap.usuario.UsuarioDto;
import soap.usuario.UsuarioService;
import soap.usuario.UsuarioService_Service;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


/**
 * Servlet implementation class ConsultaUsuario
 */
@WebServlet("/consulta-usuario")
public class ConsultaUsuario extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private UsuarioService usuarioPort;
	private ActividadTuristicaService  actividadPort;
	
	@Override
    public void init() {
       UsuarioService_Service usuarioService = new UsuarioService_Service();
       usuarioPort = usuarioService.getUsuarioServicePort();
       
       ActividadTuristicaServiceService actividadService = new ActividadTuristicaServiceService();
       actividadPort = actividadService.getActividadTuristicaServicePort();    
    
	}
	
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ConsultaUsuario() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String nickname = request.getParameter("nickname");
        if (nickname == null || nickname.isEmpty()) {
            response.sendRedirect("consultar-usuarios");
            return;
        }

        try {
            UsuarioDto usuario = usuarioPort.obtenerUsuario(nickname);
            request.setAttribute("usuario", usuario);
            
            Map<String, String> usuarioMap = new HashMap<>();
            
            if (usuario instanceof TuristaDto) usuarioMap.put(usuario.getNickname(), "Turista");
		    else if (usuario instanceof ProveedorDto) usuarioMap.put(usuario.getNickname(), "Proveedor");
            request.setAttribute("usuarioMap", usuarioMap);
            
            if (usuario instanceof ProveedorDto) {
                try {
                    List<ActividadTuristicaDto> actividades = actividadPort.obtenerActividadesPorProveedor(nickname);
                    request.setAttribute("actividadesProveedor", actividades);
                } catch (ActividadTuristicaException_Exception e) {
                    request.setAttribute("mensajeActividades", e.getMessage());
                }
            }
            
            request.getRequestDispatcher("/consulta-usuario.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "No se pudo obtener la información del usuario.");
            request.getRequestDispatcher("/consulta-usuario.jsp").forward(request, response);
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
