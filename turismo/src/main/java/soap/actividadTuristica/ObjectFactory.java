
package soap.actividadTuristica;

import javax.xml.namespace.QName;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the soap.actividadTuristica package. 
 * <p>An ObjectFactory allows you to programatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private final static QName _ActividadTuristicaException_QNAME = new QName("http://soap.turismo.com/", "ActividadTuristicaException");
    private final static QName _ActividadTuristica_QNAME = new QName("http://soap.turismo.com/", "actividadTuristica");
    private final static QName _CambiarEstadoActividad_QNAME = new QName("http://soap.turismo.com/", "cambiarEstadoActividad");
    private final static QName _CambiarEstadoActividadResponse_QNAME = new QName("http://soap.turismo.com/", "cambiarEstadoActividadResponse");
    private final static QName _EliminarActividadTuristica_QNAME = new QName("http://soap.turismo.com/", "eliminarActividadTuristica");
    private final static QName _EliminarActividadTuristicaResponse_QNAME = new QName("http://soap.turismo.com/", "eliminarActividadTuristicaResponse");
    private final static QName _GuardarActividad_QNAME = new QName("http://soap.turismo.com/", "guardarActividad");
    private final static QName _GuardarActividadResponse_QNAME = new QName("http://soap.turismo.com/", "guardarActividadResponse");
    private final static QName _ObtenerActividadPorNombre_QNAME = new QName("http://soap.turismo.com/", "obtenerActividadPorNombre");
    private final static QName _ObtenerActividadPorNombreResponse_QNAME = new QName("http://soap.turismo.com/", "obtenerActividadPorNombreResponse");
    private final static QName _ObtenerActividades_QNAME = new QName("http://soap.turismo.com/", "obtenerActividades");
    private final static QName _ObtenerActividadesAceptadas_QNAME = new QName("http://soap.turismo.com/", "obtenerActividadesAceptadas");
    private final static QName _ObtenerActividadesAceptadasResponse_QNAME = new QName("http://soap.turismo.com/", "obtenerActividadesAceptadasResponse");
    private final static QName _ObtenerActividadesPorEstado_QNAME = new QName("http://soap.turismo.com/", "obtenerActividadesPorEstado");
    private final static QName _ObtenerActividadesPorEstadoResponse_QNAME = new QName("http://soap.turismo.com/", "obtenerActividadesPorEstadoResponse");
    private final static QName _ObtenerActividadesPorProveedor_QNAME = new QName("http://soap.turismo.com/", "obtenerActividadesPorProveedor");
    private final static QName _ObtenerActividadesPorProveedorResponse_QNAME = new QName("http://soap.turismo.com/", "obtenerActividadesPorProveedorResponse");
    private final static QName _ObtenerActividadesResponse_QNAME = new QName("http://soap.turismo.com/", "obtenerActividadesResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: soap.actividadTuristica
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link ActividadTuristicaException }
     * 
     * @return
     *     the new instance of {@link ActividadTuristicaException }
     */
    public ActividadTuristicaException createActividadTuristicaException() {
        return new ActividadTuristicaException();
    }

    /**
     * Create an instance of {@link ActividadTuristica }
     * 
     * @return
     *     the new instance of {@link ActividadTuristica }
     */
    public ActividadTuristica createActividadTuristica() {
        return new ActividadTuristica();
    }

    /**
     * Create an instance of {@link CambiarEstadoActividad }
     * 
     * @return
     *     the new instance of {@link CambiarEstadoActividad }
     */
    public CambiarEstadoActividad createCambiarEstadoActividad() {
        return new CambiarEstadoActividad();
    }

    /**
     * Create an instance of {@link CambiarEstadoActividadResponse }
     * 
     * @return
     *     the new instance of {@link CambiarEstadoActividadResponse }
     */
    public CambiarEstadoActividadResponse createCambiarEstadoActividadResponse() {
        return new CambiarEstadoActividadResponse();
    }

    /**
     * Create an instance of {@link EliminarActividadTuristica }
     * 
     * @return
     *     the new instance of {@link EliminarActividadTuristica }
     */
    public EliminarActividadTuristica createEliminarActividadTuristica() {
        return new EliminarActividadTuristica();
    }

    /**
     * Create an instance of {@link EliminarActividadTuristicaResponse }
     * 
     * @return
     *     the new instance of {@link EliminarActividadTuristicaResponse }
     */
    public EliminarActividadTuristicaResponse createEliminarActividadTuristicaResponse() {
        return new EliminarActividadTuristicaResponse();
    }

    /**
     * Create an instance of {@link GuardarActividad }
     * 
     * @return
     *     the new instance of {@link GuardarActividad }
     */
    public GuardarActividad createGuardarActividad() {
        return new GuardarActividad();
    }

    /**
     * Create an instance of {@link GuardarActividadResponse }
     * 
     * @return
     *     the new instance of {@link GuardarActividadResponse }
     */
    public GuardarActividadResponse createGuardarActividadResponse() {
        return new GuardarActividadResponse();
    }

    /**
     * Create an instance of {@link ObtenerActividadPorNombre }
     * 
     * @return
     *     the new instance of {@link ObtenerActividadPorNombre }
     */
    public ObtenerActividadPorNombre createObtenerActividadPorNombre() {
        return new ObtenerActividadPorNombre();
    }

    /**
     * Create an instance of {@link ObtenerActividadPorNombreResponse }
     * 
     * @return
     *     the new instance of {@link ObtenerActividadPorNombreResponse }
     */
    public ObtenerActividadPorNombreResponse createObtenerActividadPorNombreResponse() {
        return new ObtenerActividadPorNombreResponse();
    }

    /**
     * Create an instance of {@link ObtenerActividades }
     * 
     * @return
     *     the new instance of {@link ObtenerActividades }
     */
    public ObtenerActividades createObtenerActividades() {
        return new ObtenerActividades();
    }

    /**
     * Create an instance of {@link ObtenerActividadesAceptadas }
     * 
     * @return
     *     the new instance of {@link ObtenerActividadesAceptadas }
     */
    public ObtenerActividadesAceptadas createObtenerActividadesAceptadas() {
        return new ObtenerActividadesAceptadas();
    }

    /**
     * Create an instance of {@link ObtenerActividadesAceptadasResponse }
     * 
     * @return
     *     the new instance of {@link ObtenerActividadesAceptadasResponse }
     */
    public ObtenerActividadesAceptadasResponse createObtenerActividadesAceptadasResponse() {
        return new ObtenerActividadesAceptadasResponse();
    }

    /**
     * Create an instance of {@link ObtenerActividadesPorEstado }
     * 
     * @return
     *     the new instance of {@link ObtenerActividadesPorEstado }
     */
    public ObtenerActividadesPorEstado createObtenerActividadesPorEstado() {
        return new ObtenerActividadesPorEstado();
    }

    /**
     * Create an instance of {@link ObtenerActividadesPorEstadoResponse }
     * 
     * @return
     *     the new instance of {@link ObtenerActividadesPorEstadoResponse }
     */
    public ObtenerActividadesPorEstadoResponse createObtenerActividadesPorEstadoResponse() {
        return new ObtenerActividadesPorEstadoResponse();
    }

    /**
     * Create an instance of {@link ObtenerActividadesPorProveedor }
     * 
     * @return
     *     the new instance of {@link ObtenerActividadesPorProveedor }
     */
    public ObtenerActividadesPorProveedor createObtenerActividadesPorProveedor() {
        return new ObtenerActividadesPorProveedor();
    }

    /**
     * Create an instance of {@link ObtenerActividadesPorProveedorResponse }
     * 
     * @return
     *     the new instance of {@link ObtenerActividadesPorProveedorResponse }
     */
    public ObtenerActividadesPorProveedorResponse createObtenerActividadesPorProveedorResponse() {
        return new ObtenerActividadesPorProveedorResponse();
    }

    /**
     * Create an instance of {@link ObtenerActividadesResponse }
     * 
     * @return
     *     the new instance of {@link ObtenerActividadesResponse }
     */
    public ObtenerActividadesResponse createObtenerActividadesResponse() {
        return new ObtenerActividadesResponse();
    }

    /**
     * Create an instance of {@link ActividadTuristicaDto }
     * 
     * @return
     *     the new instance of {@link ActividadTuristicaDto }
     */
    public ActividadTuristicaDto createActividadTuristicaDto() {
        return new ActividadTuristicaDto();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ActividadTuristicaException }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ActividadTuristicaException }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "ActividadTuristicaException")
    public JAXBElement<ActividadTuristicaException> createActividadTuristicaException(ActividadTuristicaException value) {
        return new JAXBElement<>(_ActividadTuristicaException_QNAME, ActividadTuristicaException.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ActividadTuristica }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ActividadTuristica }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "actividadTuristica")
    public JAXBElement<ActividadTuristica> createActividadTuristica(ActividadTuristica value) {
        return new JAXBElement<>(_ActividadTuristica_QNAME, ActividadTuristica.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link CambiarEstadoActividad }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link CambiarEstadoActividad }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "cambiarEstadoActividad")
    public JAXBElement<CambiarEstadoActividad> createCambiarEstadoActividad(CambiarEstadoActividad value) {
        return new JAXBElement<>(_CambiarEstadoActividad_QNAME, CambiarEstadoActividad.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link CambiarEstadoActividadResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link CambiarEstadoActividadResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "cambiarEstadoActividadResponse")
    public JAXBElement<CambiarEstadoActividadResponse> createCambiarEstadoActividadResponse(CambiarEstadoActividadResponse value) {
        return new JAXBElement<>(_CambiarEstadoActividadResponse_QNAME, CambiarEstadoActividadResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link EliminarActividadTuristica }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link EliminarActividadTuristica }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "eliminarActividadTuristica")
    public JAXBElement<EliminarActividadTuristica> createEliminarActividadTuristica(EliminarActividadTuristica value) {
        return new JAXBElement<>(_EliminarActividadTuristica_QNAME, EliminarActividadTuristica.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link EliminarActividadTuristicaResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link EliminarActividadTuristicaResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "eliminarActividadTuristicaResponse")
    public JAXBElement<EliminarActividadTuristicaResponse> createEliminarActividadTuristicaResponse(EliminarActividadTuristicaResponse value) {
        return new JAXBElement<>(_EliminarActividadTuristicaResponse_QNAME, EliminarActividadTuristicaResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GuardarActividad }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GuardarActividad }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "guardarActividad")
    public JAXBElement<GuardarActividad> createGuardarActividad(GuardarActividad value) {
        return new JAXBElement<>(_GuardarActividad_QNAME, GuardarActividad.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GuardarActividadResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GuardarActividadResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "guardarActividadResponse")
    public JAXBElement<GuardarActividadResponse> createGuardarActividadResponse(GuardarActividadResponse value) {
        return new JAXBElement<>(_GuardarActividadResponse_QNAME, GuardarActividadResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ObtenerActividadPorNombre }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ObtenerActividadPorNombre }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "obtenerActividadPorNombre")
    public JAXBElement<ObtenerActividadPorNombre> createObtenerActividadPorNombre(ObtenerActividadPorNombre value) {
        return new JAXBElement<>(_ObtenerActividadPorNombre_QNAME, ObtenerActividadPorNombre.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ObtenerActividadPorNombreResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ObtenerActividadPorNombreResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "obtenerActividadPorNombreResponse")
    public JAXBElement<ObtenerActividadPorNombreResponse> createObtenerActividadPorNombreResponse(ObtenerActividadPorNombreResponse value) {
        return new JAXBElement<>(_ObtenerActividadPorNombreResponse_QNAME, ObtenerActividadPorNombreResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ObtenerActividades }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ObtenerActividades }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "obtenerActividades")
    public JAXBElement<ObtenerActividades> createObtenerActividades(ObtenerActividades value) {
        return new JAXBElement<>(_ObtenerActividades_QNAME, ObtenerActividades.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ObtenerActividadesAceptadas }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ObtenerActividadesAceptadas }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "obtenerActividadesAceptadas")
    public JAXBElement<ObtenerActividadesAceptadas> createObtenerActividadesAceptadas(ObtenerActividadesAceptadas value) {
        return new JAXBElement<>(_ObtenerActividadesAceptadas_QNAME, ObtenerActividadesAceptadas.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ObtenerActividadesAceptadasResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ObtenerActividadesAceptadasResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "obtenerActividadesAceptadasResponse")
    public JAXBElement<ObtenerActividadesAceptadasResponse> createObtenerActividadesAceptadasResponse(ObtenerActividadesAceptadasResponse value) {
        return new JAXBElement<>(_ObtenerActividadesAceptadasResponse_QNAME, ObtenerActividadesAceptadasResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ObtenerActividadesPorEstado }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ObtenerActividadesPorEstado }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "obtenerActividadesPorEstado")
    public JAXBElement<ObtenerActividadesPorEstado> createObtenerActividadesPorEstado(ObtenerActividadesPorEstado value) {
        return new JAXBElement<>(_ObtenerActividadesPorEstado_QNAME, ObtenerActividadesPorEstado.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ObtenerActividadesPorEstadoResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ObtenerActividadesPorEstadoResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "obtenerActividadesPorEstadoResponse")
    public JAXBElement<ObtenerActividadesPorEstadoResponse> createObtenerActividadesPorEstadoResponse(ObtenerActividadesPorEstadoResponse value) {
        return new JAXBElement<>(_ObtenerActividadesPorEstadoResponse_QNAME, ObtenerActividadesPorEstadoResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ObtenerActividadesPorProveedor }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ObtenerActividadesPorProveedor }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "obtenerActividadesPorProveedor")
    public JAXBElement<ObtenerActividadesPorProveedor> createObtenerActividadesPorProveedor(ObtenerActividadesPorProveedor value) {
        return new JAXBElement<>(_ObtenerActividadesPorProveedor_QNAME, ObtenerActividadesPorProveedor.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ObtenerActividadesPorProveedorResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ObtenerActividadesPorProveedorResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "obtenerActividadesPorProveedorResponse")
    public JAXBElement<ObtenerActividadesPorProveedorResponse> createObtenerActividadesPorProveedorResponse(ObtenerActividadesPorProveedorResponse value) {
        return new JAXBElement<>(_ObtenerActividadesPorProveedorResponse_QNAME, ObtenerActividadesPorProveedorResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ObtenerActividadesResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ObtenerActividadesResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "obtenerActividadesResponse")
    public JAXBElement<ObtenerActividadesResponse> createObtenerActividadesResponse(ObtenerActividadesResponse value) {
        return new JAXBElement<>(_ObtenerActividadesResponse_QNAME, ObtenerActividadesResponse.class, null, value);
    }

}
