package servlets;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import soap.actividadTuristica.ActividadTuristicaDto;
import soap.actividadTuristica.ActividadTuristicaException_Exception;
import soap.actividadTuristica.ActividadTuristicaService;
import soap.actividadTuristica.ActividadTuristicaServiceService;
import soap.inscripcion.InscripcionDto;
import soap.inscripcion.InscripcionException_Exception;
import soap.inscripcion.InscripcionService;
import soap.inscripcion.InscripcionServiceService;
import soap.salidaTuristica.SalidaTuristicaDto;
import soap.salidaTuristica.SalidaTuristicaException_Exception;
import soap.salidaTuristica.SalidaTuristicaService;
import soap.salidaTuristica.SalidaTuristicaServiceService;
import soap.usuario.ProveedorDto;
import soap.usuario.TuristaDto;
import soap.usuario.UsuarioDto;
import soap.usuario.UsuarioService;
import soap.usuario.UsuarioService_Service;


/**
 * Servlet implementation class ConsultaUsuario
 */
@WebServlet("/consulta-usuario")
public class ConsultaUsuario extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private UsuarioService usuarioPort;
	private ActividadTuristicaService  actividadPort;
	private InscripcionService inscripcionPort;
	private SalidaTuristicaService salidaPort;

	@Override
    public void init() {
       UsuarioService_Service usuarioService = new UsuarioService_Service();
       usuarioPort = usuarioService.getUsuarioServicePort();

       ActividadTuristicaServiceService actividadService = new ActividadTuristicaServiceService();
       actividadPort = actividadService.getActividadTuristicaServicePort();
       
       InscripcionServiceService inscripcionService = new InscripcionServiceService();
       inscripcionPort = inscripcionService.getInscripcionServicePort();
       
       SalidaTuristicaServiceService salidaService = new SalidaTuristicaServiceService();
       salidaPort = salidaService.getSalidaTuristicaServicePort();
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

            if (usuario instanceof TuristaDto) {
				usuarioMap.put(usuario.getNickname(), "Turista");
			} else if (usuario instanceof ProveedorDto) {
				usuarioMap.put(usuario.getNickname(), "Proveedor");
			}
            request.setAttribute("usuarioMap", usuarioMap);

            if (usuario instanceof ProveedorDto) {
                try {
                    List<ActividadTuristicaDto> actividades = actividadPort.obtenerActividadesPorProveedor(nickname);
                    request.setAttribute("actividadesProveedor", actividades);
                } catch (ActividadTuristicaException_Exception e) {
                    request.setAttribute("mensajeActividades", e.getMessage());
                }
            }
            
            
            if (usuario instanceof TuristaDto) {
                try {
                    List<InscripcionDto> inscripciones = inscripcionPort.obtenerInscripcionesPorTurista(nickname);

                   
                    List<Map<String, Object>> inscripcionesConSalida = new ArrayList<>();

                    for (InscripcionDto insc : inscripciones) {
                        try {
                            
                            SalidaTuristicaDto salida = salidaPort.obtenerSalidaPorNombre(insc.getSalida());

                            
                            Map<String, Object> data = new HashMap<>();
                            data.put("inscripcion", insc);
                            data.put("salida", salida);

                            inscripcionesConSalida.add(data);
                        } catch (SalidaTuristicaException_Exception e) {
                            System.err.println("No se pudo obtener salida para la inscripción " + insc.getSalida());
                        }
                    }

                    request.setAttribute("inscripcionSalidasTurista", inscripcionesConSalida);

                } catch (InscripcionException_Exception e) {
                    request.setAttribute("mensajeInscripcionSalidas", e.getMessage());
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
