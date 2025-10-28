
package soap.inscripcion;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para obtenerInscripcionesPorTurista complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="obtenerInscripcionesPorTurista">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="nicknameTurista" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "obtenerInscripcionesPorTurista", propOrder = {
    "nicknameTurista"
})
public class ObtenerInscripcionesPorTurista {

    protected String nicknameTurista;

    /**
     * Obtiene el valor de la propiedad nicknameTurista.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNicknameTurista() {
        return nicknameTurista;
    }

    /**
     * Define el valor de la propiedad nicknameTurista.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNicknameTurista(String value) {
        this.nicknameTurista = value;
    }

}
