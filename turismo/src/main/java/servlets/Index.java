package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import soap.usuario.ProveedorDto;
import soap.usuario.UsuarioDto;
import soap.usuario.UsuarioException_Exception;
import soap.usuario.UsuarioService;
import soap.usuario.UsuarioService_Service;

import java.io.IOException;
import jakarta.servlet.http.HttpSession;


/**
 * Servlet implementation class Index
 */
@WebServlet("/index")
public class Index extends HttpServlet {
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
    public Index() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	/*protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}*/
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	HttpSession session = request.getSession(false);

        if (session != null && "logueado".equals(session.getAttribute("estado_sesion"))) {
            response.sendRedirect(request.getContextPath() + "/home.jsp");
            return;
        }

        request.getRequestDispatcher("/index.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */

	// Metodo que maneja las solicitudes POST (cuando el usuario envía las credenciales)
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String nickname = request.getParameter("inputNickname");
        String password = request.getParameter("inputPassword");
        
        try {
            UsuarioDto usuario = usuarioPort.iniciarSesion(nickname, password);

            HttpSession session = request.getSession(true);
            session.setAttribute("usuario", usuario);
            session.setAttribute("tipo_usuario", 
                (usuario instanceof ProveedorDto) ? "proveedor" : "turista");
            session.setAttribute("estado_sesion", "logueado");

            
            response.sendRedirect(request.getContextPath() + "/home");

        } catch (UsuarioException_Exception e) {
            request.setAttribute("error", e.getMessage());
            request.getRequestDispatcher("index.jsp").forward(request, response);
        }
        
        
	}


}
