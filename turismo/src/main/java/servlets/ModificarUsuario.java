package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import soap.usuario.ProveedorDto;
import soap.usuario.TuristaDto;
import soap.usuario.UsuarioDto;
import soap.usuario.UsuarioService;
import soap.usuario.UsuarioService_Service;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/**
 * Servlet implementation class ModificarUsuario
 */
@WebServlet("/modificar-usuario")
public class ModificarUsuario extends HttpServlet {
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
    public ModificarUsuario() {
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
            
            request.getRequestDispatcher("/modificar-usuario.jsp").forward(request, response);
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "No se pudo cargar el usuario para modificar.");
            request.getRequestDispatcher("/modificar-usuario.jsp").forward(request, response);
        }
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String nickname = request.getParameter("nickname");
        String nombre = request.getParameter("nombre");
        String apellido = request.getParameter("apellido");
        String email = request.getParameter("email");
        String fechaNacStr = request.getParameter("fechaNac");
        String password = request.getParameter("password");
        String nacionalidad = request.getParameter("nacionalidad");
        String sitioWeb = request.getParameter("sitioWeb");
        String descripcion = request.getParameter("descripcion");

        try {

            UsuarioDto usuarioActual = usuarioPort.obtenerUsuario(nickname);

            if (usuarioActual instanceof TuristaDto) {
             
            	usuarioPort.actualizarTurista(
                        nickname,
                        nombre,
                        apellido,
                        email,
                        password,
                        fechaNacStr,
                        nacionalidad
                );
            } else if (usuarioActual instanceof ProveedorDto) {
                
            	usuarioPort.actualizarProveedor(
                        nickname,
                        nombre,
                        apellido,
                        email,
                        password,
                        fechaNacStr,
                        descripcion,
                        sitioWeb
                );
            }

            
            response.sendRedirect("consulta-usuario?nickname=" + nickname);

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "No se pudo actualizar el usuario: " + e.getMessage());
            doGet(request, response);
        }
	}

}
