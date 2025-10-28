package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import soap.usuario.UsuarioException_Exception;
import soap.usuario.UsuarioService;
import soap.usuario.UsuarioService_Service;

import java.io.IOException;


/**
 * Servlet implementation class RegistrarTurista
 */
@WebServlet("/registrar-turista")
public class RegistrarTurista extends HttpServlet {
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
    public RegistrarTurista() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	/*protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}*/
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	request.getRequestDispatcher("/registrar-turista.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String nickname = request.getParameter("inputNickname");
   	 	String nombre = request.getParameter("inputNombre");
   	 	String apellido = request.getParameter("inputApellido");
        String email = request.getParameter("inputEmail");
        String fechaStr = request.getParameter("inputFechaNacimiento");
        String password = request.getParameter("inputPassword");
        String passwordRepetida = request.getParameter("inputPasswordRepetida");
        String nacionalidad = request.getParameter("inputNacionalidad");
        

        if (nickname == null || nickname.isEmpty() ||
            nombre == null || nombre.isEmpty() ||
            apellido == null || apellido.isEmpty() ||
            email == null || email.isEmpty() ||
            fechaStr == null || fechaStr.isEmpty() ||
            password == null || password.isEmpty() ||
            passwordRepetida == null || passwordRepetida.isEmpty() ||
            nacionalidad == null || nacionalidad.isEmpty()) {

            request.setAttribute("error", "Todos los campos son obligatorios");
            request.getRequestDispatcher("/registrar-turista.jsp").forward(request, response);
            return;
        }

        if (!password.equals(passwordRepetida)) {
            request.setAttribute("error", "Las contraseñas no coinciden");
            request.getRequestDispatcher("/registrar-turista.jsp").forward(request, response);
            return;
        }
		
        
        try {
        	usuarioPort.guardarTurista(nickname, nombre, apellido, email, password, fechaStr, nacionalidad);
			request.setAttribute("mensaje", "Turista registrado correctamente");
	        
        } catch (UsuarioException_Exception e) {
			request.setAttribute("error", e.getMessage());
		}
        
        request.getRequestDispatcher("/registrar-turista.jsp").forward(request, response);
	}

}
