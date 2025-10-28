package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import soap.usuario.ProveedorDto;
import soap.usuario.TuristaDto;
import soap.usuario.UsuarioDto;
import soap.usuario.UsuarioException_Exception;
import soap.usuario.UsuarioService;
import soap.usuario.UsuarioService_Service;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Servlet implementation class ConsultarUsuarios
 */
@WebServlet("/consultar-usuarios")
public class ConsultarUsuarios extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private UsuarioService usuarioPort;
	
	@Override
    public void init() {
       UsuarioService_Service usuarioService = new UsuarioService_Service();
       usuarioPort = usuarioService.getUsuarioServicePort();
    }
      
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ConsultarUsuarios() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			List<UsuarioDto> usuarios = usuarioPort.obtenerListaUsuarios();
			System.out.println("Cantidad de usuarios obtenidos: " + usuarios.size());
			
			Map<String, String> usuariosMap = new HashMap<>();
			for (UsuarioDto u : usuarios) {
			    if (u instanceof TuristaDto) usuariosMap.put(u.getNickname(), "Turista");
			    else if (u instanceof ProveedorDto) usuariosMap.put(u.getNickname(), "Proveedor");
			}
			
			request.setAttribute("usuarios", usuarios);
			request.setAttribute("usuariosMap", usuariosMap);
			request.getRequestDispatcher("/consultar-usuarios.jsp").forward(request, response);
	
		} catch (UsuarioException_Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			 request.getRequestDispatcher("/consultar-usuarios.jsp").forward(request, response);
		}
		// TODO Auto-generated method stub
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
