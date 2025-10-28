
package soap.inscripcion;

import javax.xml.namespace.QName;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the soap.inscripcion package. 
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

    private final static QName _InscripcionException_QNAME = new QName("http://soap.turismo.com/", "InscripcionException");
    private final static QName _EliminarInscripcion_QNAME = new QName("http://soap.turismo.com/", "eliminarInscripcion");
    private final static QName _EliminarInscripcionResponse_QNAME = new QName("http://soap.turismo.com/", "eliminarInscripcionResponse");
    private final static QName _InscribirTurista_QNAME = new QName("http://soap.turismo.com/", "inscribirTurista");
    private final static QName _InscribirTuristaResponse_QNAME = new QName("http://soap.turismo.com/", "inscribirTuristaResponse");
    private final static QName _ObtenerInscripcionPorId_QNAME = new QName("http://soap.turismo.com/", "obtenerInscripcionPorId");
    private final static QName _ObtenerInscripcionPorIdResponse_QNAME = new QName("http://soap.turismo.com/", "obtenerInscripcionPorIdResponse");
    private final static QName _ObtenerInscripcionesPorSalida_QNAME = new QName("http://soap.turismo.com/", "obtenerInscripcionesPorSalida");
    private final static QName _ObtenerInscripcionesPorSalidaResponse_QNAME = new QName("http://soap.turismo.com/", "obtenerInscripcionesPorSalidaResponse");
    private final static QName _ObtenerInscripcionesPorTurista_QNAME = new QName("http://soap.turismo.com/", "obtenerInscripcionesPorTurista");
    private final static QName _ObtenerInscripcionesPorTuristaResponse_QNAME = new QName("http://soap.turismo.com/", "obtenerInscripcionesPorTuristaResponse");
    private final static QName _ObtenerTodasLasInscripciones_QNAME = new QName("http://soap.turismo.com/", "obtenerTodasLasInscripciones");
    private final static QName _ObtenerTodasLasInscripcionesResponse_QNAME = new QName("http://soap.turismo.com/", "obtenerTodasLasInscripcionesResponse");
    private final static QName _TuristaYaInscripto_QNAME = new QName("http://soap.turismo.com/", "turistaYaInscripto");
    private final static QName _TuristaYaInscriptoResponse_QNAME = new QName("http://soap.turismo.com/", "turistaYaInscriptoResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: soap.inscripcion
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link InscripcionException }
     * 
     * @return
     *     the new instance of {@link InscripcionException }
     */
    public InscripcionException createInscripcionException() {
        return new InscripcionException();
    }

    /**
     * Create an instance of {@link EliminarInscripcion }
     * 
     * @return
     *     the new instance of {@link EliminarInscripcion }
     */
    public EliminarInscripcion createEliminarInscripcion() {
        return new EliminarInscripcion();
    }

    /**
     * Create an instance of {@link EliminarInscripcionResponse }
     * 
     * @return
     *     the new instance of {@link EliminarInscripcionResponse }
     */
    public EliminarInscripcionResponse createEliminarInscripcionResponse() {
        return new EliminarInscripcionResponse();
    }

    /**
     * Create an instance of {@link InscribirTurista }
     * 
     * @return
     *     the new instance of {@link InscribirTurista }
     */
    public InscribirTurista createInscribirTurista() {
        return new InscribirTurista();
    }

    /**
     * Create an instance of {@link InscribirTuristaResponse }
     * 
     * @return
     *     the new instance of {@link InscribirTuristaResponse }
     */
    public InscribirTuristaResponse createInscribirTuristaResponse() {
        return new InscribirTuristaResponse();
    }

    /**
     * Create an instance of {@link ObtenerInscripcionPorId }
     * 
     * @return
     *     the new instance of {@link ObtenerInscripcionPorId }
     */
    public ObtenerInscripcionPorId createObtenerInscripcionPorId() {
        return new ObtenerInscripcionPorId();
    }

    /**
     * Create an instance of {@link ObtenerInscripcionPorIdResponse }
     * 
     * @return
     *     the new instance of {@link ObtenerInscripcionPorIdResponse }
     */
    public ObtenerInscripcionPorIdResponse createObtenerInscripcionPorIdResponse() {
        return new ObtenerInscripcionPorIdResponse();
    }

    /**
     * Create an instance of {@link ObtenerInscripcionesPorSalida }
     * 
     * @return
     *     the new instance of {@link ObtenerInscripcionesPorSalida }
     */
    public ObtenerInscripcionesPorSalida createObtenerInscripcionesPorSalida() {
        return new ObtenerInscripcionesPorSalida();
    }

    /**
     * Create an instance of {@link ObtenerInscripcionesPorSalidaResponse }
     * 
     * @return
     *     the new instance of {@link ObtenerInscripcionesPorSalidaResponse }
     */
    public ObtenerInscripcionesPorSalidaResponse createObtenerInscripcionesPorSalidaResponse() {
        return new ObtenerInscripcionesPorSalidaResponse();
    }

    /**
     * Create an instance of {@link ObtenerInscripcionesPorTurista }
     * 
     * @return
     *     the new instance of {@link ObtenerInscripcionesPorTurista }
     */
    public ObtenerInscripcionesPorTurista createObtenerInscripcionesPorTurista() {
        return new ObtenerInscripcionesPorTurista();
    }

    /**
     * Create an instance of {@link ObtenerInscripcionesPorTuristaResponse }
     * 
     * @return
     *     the new instance of {@link ObtenerInscripcionesPorTuristaResponse }
     */
    public ObtenerInscripcionesPorTuristaResponse createObtenerInscripcionesPorTuristaResponse() {
        return new ObtenerInscripcionesPorTuristaResponse();
    }

    /**
     * Create an instance of {@link ObtenerTodasLasInscripciones }
     * 
     * @return
     *     the new instance of {@link ObtenerTodasLasInscripciones }
     */
    public ObtenerTodasLasInscripciones createObtenerTodasLasInscripciones() {
        return new ObtenerTodasLasInscripciones();
    }

    /**
     * Create an instance of {@link ObtenerTodasLasInscripcionesResponse }
     * 
     * @return
     *     the new instance of {@link ObtenerTodasLasInscripcionesResponse }
     */
    public ObtenerTodasLasInscripcionesResponse createObtenerTodasLasInscripcionesResponse() {
        return new ObtenerTodasLasInscripcionesResponse();
    }

    /**
     * Create an instance of {@link TuristaYaInscripto }
     * 
     * @return
     *     the new instance of {@link TuristaYaInscripto }
     */
    public TuristaYaInscripto createTuristaYaInscripto() {
        return new TuristaYaInscripto();
    }

    /**
     * Create an instance of {@link TuristaYaInscriptoResponse }
     * 
     * @return
     *     the new instance of {@link TuristaYaInscriptoResponse }
     */
    public TuristaYaInscriptoResponse createTuristaYaInscriptoResponse() {
        return new TuristaYaInscriptoResponse();
    }

    /**
     * Create an instance of {@link InscripcionDto }
     * 
     * @return
     *     the new instance of {@link InscripcionDto }
     */
    public InscripcionDto createInscripcionDto() {
        return new InscripcionDto();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link InscripcionException }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link InscripcionException }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "InscripcionException")
    public JAXBElement<InscripcionException> createInscripcionException(InscripcionException value) {
        return new JAXBElement<>(_InscripcionException_QNAME, InscripcionException.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link EliminarInscripcion }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link EliminarInscripcion }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "eliminarInscripcion")
    public JAXBElement<EliminarInscripcion> createEliminarInscripcion(EliminarInscripcion value) {
        return new JAXBElement<>(_EliminarInscripcion_QNAME, EliminarInscripcion.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link EliminarInscripcionResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link EliminarInscripcionResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "eliminarInscripcionResponse")
    public JAXBElement<EliminarInscripcionResponse> createEliminarInscripcionResponse(EliminarInscripcionResponse value) {
        return new JAXBElement<>(_EliminarInscripcionResponse_QNAME, EliminarInscripcionResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link InscribirTurista }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link InscribirTurista }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "inscribirTurista")
    public JAXBElement<InscribirTurista> createInscribirTurista(InscribirTurista value) {
        return new JAXBElement<>(_InscribirTurista_QNAME, InscribirTurista.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link InscribirTuristaResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link InscribirTuristaResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "inscribirTuristaResponse")
    public JAXBElement<InscribirTuristaResponse> createInscribirTuristaResponse(InscribirTuristaResponse value) {
        return new JAXBElement<>(_InscribirTuristaResponse_QNAME, InscribirTuristaResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ObtenerInscripcionPorId }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ObtenerInscripcionPorId }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "obtenerInscripcionPorId")
    public JAXBElement<ObtenerInscripcionPorId> createObtenerInscripcionPorId(ObtenerInscripcionPorId value) {
        return new JAXBElement<>(_ObtenerInscripcionPorId_QNAME, ObtenerInscripcionPorId.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ObtenerInscripcionPorIdResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ObtenerInscripcionPorIdResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "obtenerInscripcionPorIdResponse")
    public JAXBElement<ObtenerInscripcionPorIdResponse> createObtenerInscripcionPorIdResponse(ObtenerInscripcionPorIdResponse value) {
        return new JAXBElement<>(_ObtenerInscripcionPorIdResponse_QNAME, ObtenerInscripcionPorIdResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ObtenerInscripcionesPorSalida }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ObtenerInscripcionesPorSalida }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "obtenerInscripcionesPorSalida")
    public JAXBElement<ObtenerInscripcionesPorSalida> createObtenerInscripcionesPorSalida(ObtenerInscripcionesPorSalida value) {
        return new JAXBElement<>(_ObtenerInscripcionesPorSalida_QNAME, ObtenerInscripcionesPorSalida.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ObtenerInscripcionesPorSalidaResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ObtenerInscripcionesPorSalidaResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "obtenerInscripcionesPorSalidaResponse")
    public JAXBElement<ObtenerInscripcionesPorSalidaResponse> createObtenerInscripcionesPorSalidaResponse(ObtenerInscripcionesPorSalidaResponse value) {
        return new JAXBElement<>(_ObtenerInscripcionesPorSalidaResponse_QNAME, ObtenerInscripcionesPorSalidaResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ObtenerInscripcionesPorTurista }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ObtenerInscripcionesPorTurista }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "obtenerInscripcionesPorTurista")
    public JAXBElement<ObtenerInscripcionesPorTurista> createObtenerInscripcionesPorTurista(ObtenerInscripcionesPorTurista value) {
        return new JAXBElement<>(_ObtenerInscripcionesPorTurista_QNAME, ObtenerInscripcionesPorTurista.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ObtenerInscripcionesPorTuristaResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ObtenerInscripcionesPorTuristaResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "obtenerInscripcionesPorTuristaResponse")
    public JAXBElement<ObtenerInscripcionesPorTuristaResponse> createObtenerInscripcionesPorTuristaResponse(ObtenerInscripcionesPorTuristaResponse value) {
        return new JAXBElement<>(_ObtenerInscripcionesPorTuristaResponse_QNAME, ObtenerInscripcionesPorTuristaResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ObtenerTodasLasInscripciones }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ObtenerTodasLasInscripciones }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "obtenerTodasLasInscripciones")
    public JAXBElement<ObtenerTodasLasInscripciones> createObtenerTodasLasInscripciones(ObtenerTodasLasInscripciones value) {
        return new JAXBElement<>(_ObtenerTodasLasInscripciones_QNAME, ObtenerTodasLasInscripciones.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ObtenerTodasLasInscripcionesResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ObtenerTodasLasInscripcionesResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "obtenerTodasLasInscripcionesResponse")
    public JAXBElement<ObtenerTodasLasInscripcionesResponse> createObtenerTodasLasInscripcionesResponse(ObtenerTodasLasInscripcionesResponse value) {
        return new JAXBElement<>(_ObtenerTodasLasInscripcionesResponse_QNAME, ObtenerTodasLasInscripcionesResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link TuristaYaInscripto }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link TuristaYaInscripto }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "turistaYaInscripto")
    public JAXBElement<TuristaYaInscripto> createTuristaYaInscripto(TuristaYaInscripto value) {
        return new JAXBElement<>(_TuristaYaInscripto_QNAME, TuristaYaInscripto.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link TuristaYaInscriptoResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link TuristaYaInscriptoResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "turistaYaInscriptoResponse")
    public JAXBElement<TuristaYaInscriptoResponse> createTuristaYaInscriptoResponse(TuristaYaInscriptoResponse value) {
        return new JAXBElement<>(_TuristaYaInscriptoResponse_QNAME, TuristaYaInscriptoResponse.class, null, value);
    }

}
