
package soap.usuario;

import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para proveedorDto complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="proveedorDto">
 *   <complexContent>
 *     <extension base="{http://soap.turismo.com/}usuarioDto">
 *       <sequence>
 *         <element name="descripcionGeneral" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="linkSitioWeb" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="nombresActividades" type="{http://www.w3.org/2001/XMLSchema}string" maxOccurs="unbounded" minOccurs="0"/>
 *       </sequence>
 *     </extension>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "proveedorDto", propOrder = {
    "descripcionGeneral",
    "linkSitioWeb",
    "nombresActividades"
})
public class ProveedorDto
    extends UsuarioDto
{

    protected String descripcionGeneral;
    protected String linkSitioWeb;
    @XmlElement(nillable = true)
    protected List<String> nombresActividades;

    /**
     * Obtiene el valor de la propiedad descripcionGeneral.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDescripcionGeneral() {
        return descripcionGeneral;
    }

    /**
     * Define el valor de la propiedad descripcionGeneral.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setDescripcionGeneral(String value) {
        this.descripcionGeneral = value;
    }

    /**
     * Obtiene el valor de la propiedad linkSitioWeb.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLinkSitioWeb() {
        return linkSitioWeb;
    }

    /**
     * Define el valor de la propiedad linkSitioWeb.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLinkSitioWeb(String value) {
        this.linkSitioWeb = value;
    }

    /**
     * Gets the value of the nombresActividades property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a {@code set} method for the nombresActividades property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getNombresActividades().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link String }
     * 
     * 
     * @return
     *     The value of the nombresActividades property.
     */
    public List<String> getNombresActividades() {
        if (nombresActividades == null) {
            nombresActividades = new ArrayList<>();
        }
        return this.nombresActividades;
    }

}
