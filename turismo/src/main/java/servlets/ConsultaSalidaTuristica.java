package servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import soap.actividadTuristica.ActividadTuristicaDto;
import soap.actividadTuristica.ActividadTuristicaService;
import soap.actividadTuristica.ActividadTuristicaServiceService;
import soap.salidaTuristica.SalidaTuristicaDto;
import soap.salidaTuristica.SalidaTuristicaService;
import soap.salidaTuristica.SalidaTuristicaServiceService;

import java.io.IOException;
import java.util.List;

/**
 * Servlet implementation class ConsultaSalidaTuristica
 * Maneja el caso de uso "Consulta de Salida Turística"
 * Permite a visitantes, proveedores y turistas consultar salidas de actividades confirmadas
 */
@WebServlet("/consulta-salida-turistica")
public class ConsultaSalidaTuristica extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private ActividadTuristicaService actividadPort;
    private SalidaTuristicaService salidaPort;

    @Override
    public void init() {
        ActividadTuristicaServiceService actividadService = new ActividadTuristicaServiceService();
        actividadPort = actividadService.getActividadTuristicaServicePort();
        
        SalidaTuristicaServiceService salidaService = new SalidaTuristicaServiceService();
        salidaPort = salidaService.getSalidaTuristicaServicePort();
    }

    public ConsultaSalidaTuristica() {
        super();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String accion = request.getParameter("accion");

        try {
            if (accion == null) {
                
                List<ActividadTuristicaDto> actividadesConfirmadas = actividadPort.obtenerActividadesAceptadas();
                request.setAttribute("actividades", actividadesConfirmadas);
                request.setAttribute("paso", "1");
                request.getRequestDispatcher("/consulta-salida-turistica.jsp").forward(request, response);

            } else if ("salidas".equals(accion)) {
                
                String nombreActividad = request.getParameter("actividad");
                if (nombreActividad != null && !nombreActividad.trim().isEmpty()) {
                    ActividadTuristicaDto actividad = actividadPort.obtenerActividadPorNombre(nombreActividad);
                    if (actividad != null) {
                        List<SalidaTuristicaDto> salidas = salidaPort.obtenerSalidasPorActividad(nombreActividad);
                        request.setAttribute("actividad", actividad);
                        request.setAttribute("salidas", salidas);
                        request.setAttribute("paso", "2");
                        request.getRequestDispatcher("/consulta-salida-turistica.jsp").forward(request, response);
                    } else {
                        
                        response.sendRedirect("consulta-salida-turistica");
                    }
                } else {
                    
                    response.sendRedirect("consulta-salida-turistica");
                }

            } else if ("detalle".equals(accion)) {
                
                String nombreSalida = request.getParameter("salida");
                if (nombreSalida != null && !nombreSalida.trim().isEmpty()) {
                    response.sendRedirect("detalle-salida?salida=" + nombreSalida);
                } else {
                    
                    String nombreActividad = request.getParameter("actividad");
                    if (nombreActividad != null && !nombreActividad.trim().isEmpty()) {
                        response.sendRedirect("consulta-salida-turistica?accion=salidas&actividad=" + nombreActividad);
                    } else {
                        
                        response.sendRedirect("consulta-salida-turistica");
                    }
                }
            } else {
               
                response.sendRedirect("consulta-salida-turistica");
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Error al consultar las salidas turísticas: " + e.getMessage());
            request.getRequestDispatcher("/consulta-salida-turistica.jsp").forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
}
