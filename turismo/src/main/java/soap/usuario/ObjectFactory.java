
package soap.usuario;

import javax.xml.namespace.QName;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the soap.usuario package. 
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

    private final static QName _ActualizarProveedor_QNAME = new QName("http://soap.turismo.com/", "ActualizarProveedor");
    private final static QName _ActualizarProveedorResponse_QNAME = new QName("http://soap.turismo.com/", "ActualizarProveedorResponse");
    private final static QName _ActualizarTurista_QNAME = new QName("http://soap.turismo.com/", "ActualizarTurista");
    private final static QName _ActualizarTuristaResponse_QNAME = new QName("http://soap.turismo.com/", "ActualizarTuristaResponse");
    private final static QName _EliminarUsuario_QNAME = new QName("http://soap.turismo.com/", "EliminarUsuario");
    private final static QName _EliminarUsuarioResponse_QNAME = new QName("http://soap.turismo.com/", "EliminarUsuarioResponse");
    private final static QName _GuardarProveedor_QNAME = new QName("http://soap.turismo.com/", "GuardarProveedor");
    private final static QName _GuardarProveedorResponse_QNAME = new QName("http://soap.turismo.com/", "GuardarProveedorResponse");
    private final static QName _GuardarTurista_QNAME = new QName("http://soap.turismo.com/", "GuardarTurista");
    private final static QName _GuardarTuristaResponse_QNAME = new QName("http://soap.turismo.com/", "GuardarTuristaResponse");
    private final static QName _ObtenerListaUsuarios_QNAME = new QName("http://soap.turismo.com/", "ObtenerListaUsuarios");
    private final static QName _ObtenerListaUsuariosResponse_QNAME = new QName("http://soap.turismo.com/", "ObtenerListaUsuariosResponse");
    private final static QName _ObtenerUsuario_QNAME = new QName("http://soap.turismo.com/", "ObtenerUsuario");
    private final static QName _ObtenerUsuarioResponse_QNAME = new QName("http://soap.turismo.com/", "ObtenerUsuarioResponse");
    private final static QName _UsuarioException_QNAME = new QName("http://soap.turismo.com/", "UsuarioException");
    private final static QName _IniciarSesion_QNAME = new QName("http://soap.turismo.com/", "iniciarSesion");
    private final static QName _IniciarSesionResponse_QNAME = new QName("http://soap.turismo.com/", "iniciarSesionResponse");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: soap.usuario
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link ActualizarProveedor }
     * 
     * @return
     *     the new instance of {@link ActualizarProveedor }
     */
    public ActualizarProveedor createActualizarProveedor() {
        return new ActualizarProveedor();
    }

    /**
     * Create an instance of {@link ActualizarProveedorResponse }
     * 
     * @return
     *     the new instance of {@link ActualizarProveedorResponse }
     */
    public ActualizarProveedorResponse createActualizarProveedorResponse() {
        return new ActualizarProveedorResponse();
    }

    /**
     * Create an instance of {@link ActualizarTurista }
     * 
     * @return
     *     the new instance of {@link ActualizarTurista }
     */
    public ActualizarTurista createActualizarTurista() {
        return new ActualizarTurista();
    }

    /**
     * Create an instance of {@link ActualizarTuristaResponse }
     * 
     * @return
     *     the new instance of {@link ActualizarTuristaResponse }
     */
    public ActualizarTuristaResponse createActualizarTuristaResponse() {
        return new ActualizarTuristaResponse();
    }

    /**
     * Create an instance of {@link EliminarUsuario }
     * 
     * @return
     *     the new instance of {@link EliminarUsuario }
     */
    public EliminarUsuario createEliminarUsuario() {
        return new EliminarUsuario();
    }

    /**
     * Create an instance of {@link EliminarUsuarioResponse }
     * 
     * @return
     *     the new instance of {@link EliminarUsuarioResponse }
     */
    public EliminarUsuarioResponse createEliminarUsuarioResponse() {
        return new EliminarUsuarioResponse();
    }

    /**
     * Create an instance of {@link GuardarProveedor }
     * 
     * @return
     *     the new instance of {@link GuardarProveedor }
     */
    public GuardarProveedor createGuardarProveedor() {
        return new GuardarProveedor();
    }

    /**
     * Create an instance of {@link GuardarProveedorResponse }
     * 
     * @return
     *     the new instance of {@link GuardarProveedorResponse }
     */
    public GuardarProveedorResponse createGuardarProveedorResponse() {
        return new GuardarProveedorResponse();
    }

    /**
     * Create an instance of {@link GuardarTurista }
     * 
     * @return
     *     the new instance of {@link GuardarTurista }
     */
    public GuardarTurista createGuardarTurista() {
        return new GuardarTurista();
    }

    /**
     * Create an instance of {@link GuardarTuristaResponse }
     * 
     * @return
     *     the new instance of {@link GuardarTuristaResponse }
     */
    public GuardarTuristaResponse createGuardarTuristaResponse() {
        return new GuardarTuristaResponse();
    }

    /**
     * Create an instance of {@link ObtenerListaUsuarios }
     * 
     * @return
     *     the new instance of {@link ObtenerListaUsuarios }
     */
    public ObtenerListaUsuarios createObtenerListaUsuarios() {
        return new ObtenerListaUsuarios();
    }

    /**
     * Create an instance of {@link ObtenerListaUsuariosResponse }
     * 
     * @return
     *     the new instance of {@link ObtenerListaUsuariosResponse }
     */
    public ObtenerListaUsuariosResponse createObtenerListaUsuariosResponse() {
        return new ObtenerListaUsuariosResponse();
    }

    /**
     * Create an instance of {@link ObtenerUsuario }
     * 
     * @return
     *     the new instance of {@link ObtenerUsuario }
     */
    public ObtenerUsuario createObtenerUsuario() {
        return new ObtenerUsuario();
    }

    /**
     * Create an instance of {@link ObtenerUsuarioResponse }
     * 
     * @return
     *     the new instance of {@link ObtenerUsuarioResponse }
     */
    public ObtenerUsuarioResponse createObtenerUsuarioResponse() {
        return new ObtenerUsuarioResponse();
    }

    /**
     * Create an instance of {@link UsuarioException }
     * 
     * @return
     *     the new instance of {@link UsuarioException }
     */
    public UsuarioException createUsuarioException() {
        return new UsuarioException();
    }

    /**
     * Create an instance of {@link IniciarSesion }
     * 
     * @return
     *     the new instance of {@link IniciarSesion }
     */
    public IniciarSesion createIniciarSesion() {
        return new IniciarSesion();
    }

    /**
     * Create an instance of {@link IniciarSesionResponse }
     * 
     * @return
     *     the new instance of {@link IniciarSesionResponse }
     */
    public IniciarSesionResponse createIniciarSesionResponse() {
        return new IniciarSesionResponse();
    }

    /**
     * Create an instance of {@link TuristaDto }
     * 
     * @return
     *     the new instance of {@link TuristaDto }
     */
    public TuristaDto createTuristaDto() {
        return new TuristaDto();
    }

    /**
     * Create an instance of {@link ProveedorDto }
     * 
     * @return
     *     the new instance of {@link ProveedorDto }
     */
    public ProveedorDto createProveedorDto() {
        return new ProveedorDto();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ActualizarProveedor }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ActualizarProveedor }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "ActualizarProveedor")
    public JAXBElement<ActualizarProveedor> createActualizarProveedor(ActualizarProveedor value) {
        return new JAXBElement<>(_ActualizarProveedor_QNAME, ActualizarProveedor.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ActualizarProveedorResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ActualizarProveedorResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "ActualizarProveedorResponse")
    public JAXBElement<ActualizarProveedorResponse> createActualizarProveedorResponse(ActualizarProveedorResponse value) {
        return new JAXBElement<>(_ActualizarProveedorResponse_QNAME, ActualizarProveedorResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ActualizarTurista }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ActualizarTurista }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "ActualizarTurista")
    public JAXBElement<ActualizarTurista> createActualizarTurista(ActualizarTurista value) {
        return new JAXBElement<>(_ActualizarTurista_QNAME, ActualizarTurista.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ActualizarTuristaResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ActualizarTuristaResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "ActualizarTuristaResponse")
    public JAXBElement<ActualizarTuristaResponse> createActualizarTuristaResponse(ActualizarTuristaResponse value) {
        return new JAXBElement<>(_ActualizarTuristaResponse_QNAME, ActualizarTuristaResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link EliminarUsuario }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link EliminarUsuario }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "EliminarUsuario")
    public JAXBElement<EliminarUsuario> createEliminarUsuario(EliminarUsuario value) {
        return new JAXBElement<>(_EliminarUsuario_QNAME, EliminarUsuario.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link EliminarUsuarioResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link EliminarUsuarioResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "EliminarUsuarioResponse")
    public JAXBElement<EliminarUsuarioResponse> createEliminarUsuarioResponse(EliminarUsuarioResponse value) {
        return new JAXBElement<>(_EliminarUsuarioResponse_QNAME, EliminarUsuarioResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GuardarProveedor }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GuardarProveedor }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "GuardarProveedor")
    public JAXBElement<GuardarProveedor> createGuardarProveedor(GuardarProveedor value) {
        return new JAXBElement<>(_GuardarProveedor_QNAME, GuardarProveedor.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GuardarProveedorResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GuardarProveedorResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "GuardarProveedorResponse")
    public JAXBElement<GuardarProveedorResponse> createGuardarProveedorResponse(GuardarProveedorResponse value) {
        return new JAXBElement<>(_GuardarProveedorResponse_QNAME, GuardarProveedorResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GuardarTurista }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GuardarTurista }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "GuardarTurista")
    public JAXBElement<GuardarTurista> createGuardarTurista(GuardarTurista value) {
        return new JAXBElement<>(_GuardarTurista_QNAME, GuardarTurista.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link GuardarTuristaResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link GuardarTuristaResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "GuardarTuristaResponse")
    public JAXBElement<GuardarTuristaResponse> createGuardarTuristaResponse(GuardarTuristaResponse value) {
        return new JAXBElement<>(_GuardarTuristaResponse_QNAME, GuardarTuristaResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ObtenerListaUsuarios }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ObtenerListaUsuarios }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "ObtenerListaUsuarios")
    public JAXBElement<ObtenerListaUsuarios> createObtenerListaUsuarios(ObtenerListaUsuarios value) {
        return new JAXBElement<>(_ObtenerListaUsuarios_QNAME, ObtenerListaUsuarios.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ObtenerListaUsuariosResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ObtenerListaUsuariosResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "ObtenerListaUsuariosResponse")
    public JAXBElement<ObtenerListaUsuariosResponse> createObtenerListaUsuariosResponse(ObtenerListaUsuariosResponse value) {
        return new JAXBElement<>(_ObtenerListaUsuariosResponse_QNAME, ObtenerListaUsuariosResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ObtenerUsuario }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ObtenerUsuario }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "ObtenerUsuario")
    public JAXBElement<ObtenerUsuario> createObtenerUsuario(ObtenerUsuario value) {
        return new JAXBElement<>(_ObtenerUsuario_QNAME, ObtenerUsuario.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ObtenerUsuarioResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ObtenerUsuarioResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "ObtenerUsuarioResponse")
    public JAXBElement<ObtenerUsuarioResponse> createObtenerUsuarioResponse(ObtenerUsuarioResponse value) {
        return new JAXBElement<>(_ObtenerUsuarioResponse_QNAME, ObtenerUsuarioResponse.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link UsuarioException }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link UsuarioException }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "UsuarioException")
    public JAXBElement<UsuarioException> createUsuarioException(UsuarioException value) {
        return new JAXBElement<>(_UsuarioException_QNAME, UsuarioException.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link IniciarSesion }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link IniciarSesion }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "iniciarSesion")
    public JAXBElement<IniciarSesion> createIniciarSesion(IniciarSesion value) {
        return new JAXBElement<>(_IniciarSesion_QNAME, IniciarSesion.class, null, value);
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link IniciarSesionResponse }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link IniciarSesionResponse }{@code >}
     */
    @XmlElementDecl(namespace = "http://soap.turismo.com/", name = "iniciarSesionResponse")
    public JAXBElement<IniciarSesionResponse> createIniciarSesionResponse(IniciarSesionResponse value) {
        return new JAXBElement<>(_IniciarSesionResponse_QNAME, IniciarSesionResponse.class, null, value);
    }

}
