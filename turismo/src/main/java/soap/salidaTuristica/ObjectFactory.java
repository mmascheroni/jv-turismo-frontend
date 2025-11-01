
package soap.salidaTuristica;

import javax.xml.namespace.QName;

import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;


/**
 * This object contains factory methods for each
 * Java content interface and Java element interface
 * generated in the soap.salidaTuristica package.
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

    private final static QName _SalidaTuristicaException_QNAME = new QName("http://soap.turismo.com/", "SalidaTuristicaException");
    private final static QName _ActividadTuristica_QNAME = new QName("http://soap.turismo.com/", "actividadTuristica");
    private final static QName _CantidadMaxTuristas_QNAME = new QName("http://soap.turismo.com/", "cantidadMaxTuristas");
    private final static QName _CantidadMaxTuristasResponse_QNAME = new QName("http://soap.turismo.com/", "cantidadMaxTuristasResponse");
    private final static QName _EliminarSalida_QNAME = new QName("http://soap.turismo.com/", "eliminarSalida");
    private final static QName _EliminarSalidaResponse_QNAME = new QName("http://soap.turismo.com/", "eliminarSalidaResponse");
    private final static QName _GuardarSalida_QNAME = new QName("http://soap.turismo.com/", "guardarSalida");
    private final static QName _GuardarSalidaResponse_QNAME = new QName("http://soap.turismo.com/", "guardarSalidaResponse");
    private final static QName _ObtenerSalidaPorNombre_QNAME = new QName("http://soap.turismo.com/", "obtenerSalidaPorNombre");
    private final static QName _ObtenerSalidaPorNombreResponse_QNAME = new QName("http://soap.turismo.com/", "obtenerSalidaPorNombreResponse");
    private final static QName _ObtenerSalidas_QNAME = new QName("http://soap.turismo.com/", "obtenerSalidas");
    private final static QName _ObtenerSalidasConCupoDisponible_QNAME = new QName("http://soap.turismo.com/", "obtenerSalidasConCupoDisponible");
    private final static QName _ObtenerSalidasConCupoDisponibleResponse_QNAME = new QName("http://soap.turismo.com/", "obtenerSalidasConCupoDisponibleResponse");
    private final static QName _ObtenerSalidasPorActividad_QNAME = new QName("http://soap.turismo.com/", "obtenerSalidasPorActividad");
    private final static QName _ObtenerSalidasPorActividadResponse_QNAME = new QName("http://soap.turismo.com/", "obtenerSalidasPorActividadResponse");
    private final static QName _ObtenerSalidasPorProveedor_QNAME = new QName("http://soap.turismo.com/", "obtenerSalidasPorProveedor");
    private final static QName _ObtenerSalidasPorProveedorResponse_QNAME = new QName("http://soap.turismo.com/", "obtenerSalidasPorProveedorResponse");
    private final static QName _ObtenerSalidasResponse_QNAME = new QName("http://soap.turismo.com/", "obtenerSalidasResponse");
    private final static QName _TotalInscriptos_QNAME = new QName("http://soap.turismo.com/", "totalInscriptos");
    private final static QName _TotalInscriptosResponse_QNAME = new QName("http://soap.turismo.com/", "totalInscriptosResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: soap.salidaTuristica
     *
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link SalidaTuristicaException }
     *
     * @return
     *     the new instance of {@link SalidaTuristicaException }
     */
    public SalidaTuristicaException createSalidaTuristicaException() {
        return new SalidaTuristicaException();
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
     * Create an instance of {@link CantidadMaxTuristas }
     *
     * @return
     *     the new instance of {@link CantidadMaxTuristas }
     */
    public CantidadMaxTuristas createCantidadMaxTuristas() {
        return new CantidadMaxTuristas();
    }

    /**
     * Create an instance of {@link CantidadMaxTuristasResponse }
     *
     * @return
     *     the new instance of {@link CantidadMaxTuristasResponse }
     */
    public CantidadMaxTuristasResponse createCantidadMaxTuristasResponse() {
        return new CantidadMaxTuristasResponse();
    }

    /**
     * Create an instance of {@link EliminarSalida }
     *
     * @return
     *     the new instance of {@link EliminarSalida }
     */
    public EliminarSalida createEliminarSalida() {
        return new EliminarSalida();
    }

    /**
     * Create an instance of {@link EliminarSalidaResponse }
     *
     * @return
     *     the new instance of {@link EliminarSalidaResponse }
     */
    public EliminarSalidaResponse createEliminarSalidaResponse() {
        return new EliminarSalidaResponse();
    }

    /**
     * Create an instance of {@link GuardarSalida }
     *
     * @return
     *     the new instance of {@link GuardarSalida }
     */
    public GuardarSalida createGuardarSalida() {
        return new GuardarSalida();
    }

    /**
     * Create an instance of {@link GuardarSalidaResponse }
     *
     * @return
     *     the new instance of {@link GuardarSalidaResponse }
     */
    public GuardarSalidaResponse createGuardarSalidaResponse() {
        return new GuardarSalidaResponse();
    }

    /**
     * Create an instance of {@link ObtenerSalidaPorNombre }
     *
     * @return
     *     the new instance of {@link ObtenerSalidaPorNombre }
     */
    public ObtenerSalidaPorNombre createObtenerSalidaPorNombre() {
        return new ObtenerSalidaPorNombre();
    }

    /**
     * Create an instance of {@link ObtenerSalidaPorNombreResponse }
     *
     * @return
     *     the new instance of {@link ObtenerSalidaPorNombreResponse }
     */
    public ObtenerSalidaPorNombreResponse createObtenerSalidaPorNombreResponse() {
        return new ObtenerSalidaPorNombreResponse();
    }

    /**
     * Create an instance of {@link ObtenerSalidas }
     *
     * @return
     *     the new instance of {@link ObtenerSalidas }
     */
    public ObtenerSalidas createObtenerSalidas() {
        return new ObtenerSalidas();
    }

    /**
     * Create an instance of {@link ObtenerSalidasConCupoDisponible }
     *
     * @return
     *     the new instance of {@link ObtenerSalidasConCupoDisponible }
     */
    public ObtenerSalidasConCupoDisponible createObtenerSalidasConCupoDisponible() {
        return new ObtenerSalidasConCupoDisponible();
    }

    /**
     * Create an instance of {@link ObtenerSalidasConCupoDisponibleResponse }
     *
     * @return
     *     the new instance of {@link ObtenerSalidasConCupoDisponibleResponse }
     */
    public ObtenerSalidasConCupoDisponibleResponse createObtenerSalidasConCupoDisponibleResponse() {
        return new ObtenerSalidasConCupoDisponibleResponse();
    }

    /**
     * Create an instance of {@link ObtenerSalidasPorActividad }
     *
     * @return
     *     the new instance of {@link ObtenerSalidasPorActividad }
     */
    public ObtenerSalidasPorActividad createObtenerSalidasPorActividad() {
        return new ObtenerSalidasPorActividad();
    }

    /**
     * Create an instance of {@link ObtenerSalidasPorActividadResponse }
     *
     * @return
     *     the new instance of {@link ObtenerSalidasPorActividadResponse }
     */
    public ObtenerSalidasPorActividadResponse createObtenerSalidasPorActividadResponse() {
        return new ObtenerSalidasPorActividadResponse();
    }

    /**
     * Create an instance of {@link ObtenerSalidasPorProveedor }
     *
     * @return
     *     the new instance of {@link ObtenerSalidasPorProveedor }
     */
    public ObtenerSalidasPorProveedor createObtenerSalidasPorProveedor() {
        return new ObtenerSalidasPorProveedor();
    }

    /**
     * Create an instance of {@link ObtenerSalidasPorProveedorResponse }
     *
     * @return
     *     the new instance of {@link ObtenerSalidasPorProveedorResponse }
     */
    public ObtenerSalidasPorProveedorResponse createObtenerSalidasPorProveedorResponse() {
        return new ObtenerSalidasPorProveedorResponse();
    }

    /**
     * Create an instance of {@link ObtenerSalidasResponse }
     *
     * @return
     *     the new instance of {@link ObtenerSalidasResponse }
     */
    public ObtenerSalidasResponse createObtenerSalidasResponse() {
        return new ObtenerSalidasResponse();
    }

    /**
     * Create an instance of {@link TotalInscriptos }
     *
     * @return
     *     the new instance of {@link TotalInscriptos }
     */
    public TotalInscriptos createTotalInscriptos() {
        return new TotalInscriptos();
    }

    /**
     * Create an instance of {@link TotalInscriptosResponse }
     *
     * @return
     *     the new instance of {@link TotalInscriptosResponse }
     */
    public TotalInscriptosResponse createTotalInscriptosResponse() {
        return new TotalInscriptosResponse();
    }

    /**
     * Create an instance of {@link SalidaTuristicaDto }
     *
     * @return
     *     the new instance of {@link SalidaTuristicaDto }
     */
    public SalidaTuristicaDto createSalidaTuristicaDto() {
        return new SalidaTuristicaDto();
    }

    /**
     * Create an instance of {@link SalidaTuristica }
     *
     * @return
     *     the new instance of {@link SalidaTuristica }
     */
    public SalidaTuristica createSalidaTuristica() {
        return new SalidaTuristica();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link SalidaTuristicaException }{@code >}
     *
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link SalidaTuristicaException }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "SalidaTuristicaException")
    public JAXBElement<SalidaTuristicaException> createSalidaTuristicaException(SalidaTuristicaException value) {
        return new JAXBElement<>(_SalidaTuristicaException_QNAME, SalidaTuristicaException.class, null, value);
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
     * Create an instance of {@link JAXBElement }{@code <}{@link CantidadMaxTuristas }{@code >}
     *
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link CantidadMaxTuristas }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "cantidadMaxTuristas")
    public JAXBElement<CantidadMaxTuristas> createCantidadMaxTuristas(CantidadMaxTuristas value) {
        return new JAXBElement<>(_CantidadMaxTuristas_QNAME, CantidadMaxTuristas.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link CantidadMaxTuristasResponse }{@code >}
     *
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link CantidadMaxTuristasResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "cantidadMaxTuristasResponse")
    public JAXBElement<CantidadMaxTuristasResponse> createCantidadMaxTuristasResponse(CantidadMaxTuristasResponse value) {
        return new JAXBElement<>(_CantidadMaxTuristasResponse_QNAME, CantidadMaxTuristasResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link EliminarSalida }{@code >}
     *
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link EliminarSalida }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "eliminarSalida")
    public JAXBElement<EliminarSalida> createEliminarSalida(EliminarSalida value) {
        return new JAXBElement<>(_EliminarSalida_QNAME, EliminarSalida.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link EliminarSalidaResponse }{@code >}
     *
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link EliminarSalidaResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "eliminarSalidaResponse")
    public JAXBElement<EliminarSalidaResponse> createEliminarSalidaResponse(EliminarSalidaResponse value) {
        return new JAXBElement<>(_EliminarSalidaResponse_QNAME, EliminarSalidaResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GuardarSalida }{@code >}
     *
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GuardarSalida }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "guardarSalida")
    public JAXBElement<GuardarSalida> createGuardarSalida(GuardarSalida value) {
        return new JAXBElement<>(_GuardarSalida_QNAME, GuardarSalida.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GuardarSalidaResponse }{@code >}
     *
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GuardarSalidaResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "guardarSalidaResponse")
    public JAXBElement<GuardarSalidaResponse> createGuardarSalidaResponse(GuardarSalidaResponse value) {
        return new JAXBElement<>(_GuardarSalidaResponse_QNAME, GuardarSalidaResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ObtenerSalidaPorNombre }{@code >}
     *
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ObtenerSalidaPorNombre }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "obtenerSalidaPorNombre")
    public JAXBElement<ObtenerSalidaPorNombre> createObtenerSalidaPorNombre(ObtenerSalidaPorNombre value) {
        return new JAXBElement<>(_ObtenerSalidaPorNombre_QNAME, ObtenerSalidaPorNombre.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ObtenerSalidaPorNombreResponse }{@code >}
     *
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ObtenerSalidaPorNombreResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "obtenerSalidaPorNombreResponse")
    public JAXBElement<ObtenerSalidaPorNombreResponse> createObtenerSalidaPorNombreResponse(ObtenerSalidaPorNombreResponse value) {
        return new JAXBElement<>(_ObtenerSalidaPorNombreResponse_QNAME, ObtenerSalidaPorNombreResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ObtenerSalidas }{@code >}
     *
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ObtenerSalidas }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "obtenerSalidas")
    public JAXBElement<ObtenerSalidas> createObtenerSalidas(ObtenerSalidas value) {
        return new JAXBElement<>(_ObtenerSalidas_QNAME, ObtenerSalidas.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ObtenerSalidasConCupoDisponible }{@code >}
     *
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ObtenerSalidasConCupoDisponible }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "obtenerSalidasConCupoDisponible")
    public JAXBElement<ObtenerSalidasConCupoDisponible> createObtenerSalidasConCupoDisponible(ObtenerSalidasConCupoDisponible value) {
        return new JAXBElement<>(_ObtenerSalidasConCupoDisponible_QNAME, ObtenerSalidasConCupoDisponible.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ObtenerSalidasConCupoDisponibleResponse }{@code >}
     *
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ObtenerSalidasConCupoDisponibleResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "obtenerSalidasConCupoDisponibleResponse")
    public JAXBElement<ObtenerSalidasConCupoDisponibleResponse> createObtenerSalidasConCupoDisponibleResponse(ObtenerSalidasConCupoDisponibleResponse value) {
        return new JAXBElement<>(_ObtenerSalidasConCupoDisponibleResponse_QNAME, ObtenerSalidasConCupoDisponibleResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ObtenerSalidasPorActividad }{@code >}
     *
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ObtenerSalidasPorActividad }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "obtenerSalidasPorActividad")
    public JAXBElement<ObtenerSalidasPorActividad> createObtenerSalidasPorActividad(ObtenerSalidasPorActividad value) {
        return new JAXBElement<>(_ObtenerSalidasPorActividad_QNAME, ObtenerSalidasPorActividad.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ObtenerSalidasPorActividadResponse }{@code >}
     *
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ObtenerSalidasPorActividadResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "obtenerSalidasPorActividadResponse")
    public JAXBElement<ObtenerSalidasPorActividadResponse> createObtenerSalidasPorActividadResponse(ObtenerSalidasPorActividadResponse value) {
        return new JAXBElement<>(_ObtenerSalidasPorActividadResponse_QNAME, ObtenerSalidasPorActividadResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ObtenerSalidasPorProveedor }{@code >}
     *
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ObtenerSalidasPorProveedor }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "obtenerSalidasPorProveedor")
    public JAXBElement<ObtenerSalidasPorProveedor> createObtenerSalidasPorProveedor(ObtenerSalidasPorProveedor value) {
        return new JAXBElement<>(_ObtenerSalidasPorProveedor_QNAME, ObtenerSalidasPorProveedor.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ObtenerSalidasPorProveedorResponse }{@code >}
     *
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ObtenerSalidasPorProveedorResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "obtenerSalidasPorProveedorResponse")
    public JAXBElement<ObtenerSalidasPorProveedorResponse> createObtenerSalidasPorProveedorResponse(ObtenerSalidasPorProveedorResponse value) {
        return new JAXBElement<>(_ObtenerSalidasPorProveedorResponse_QNAME, ObtenerSalidasPorProveedorResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ObtenerSalidasResponse }{@code >}
     *
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ObtenerSalidasResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "obtenerSalidasResponse")
    public JAXBElement<ObtenerSalidasResponse> createObtenerSalidasResponse(ObtenerSalidasResponse value) {
        return new JAXBElement<>(_ObtenerSalidasResponse_QNAME, ObtenerSalidasResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link TotalInscriptos }{@code >}
     *
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link TotalInscriptos }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "totalInscriptos")
    public JAXBElement<TotalInscriptos> createTotalInscriptos(TotalInscriptos value) {
        return new JAXBElement<>(_TotalInscriptos_QNAME, TotalInscriptos.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link TotalInscriptosResponse }{@code >}
     *
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link TotalInscriptosResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "totalInscriptosResponse")
    public JAXBElement<TotalInscriptosResponse> createTotalInscriptosResponse(TotalInscriptosResponse value) {
        return new JAXBElement<>(_TotalInscriptosResponse_QNAME, TotalInscriptosResponse.class, null, value);
    }

}
