
package soap.salidaTuristica;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para salidaTuristica complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>{@code
 * <complexType name="salidaTuristica">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="actividad" type="{http://soap.turismo.com/}actividadTuristica" minOccurs="0"/>
 *         <element name="cantidadMaxTuristas" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         <element name="costoPorTurista" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *         <element name="fechaAlta" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="fechaSalida" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="horaSalida" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="lugarSalida" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *         <element name="nombre" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "salidaTuristica", propOrder = {
    "actividad",
    "cantidadMaxTuristas",
    "costoPorTurista",
    "fechaAlta",
    "fechaSalida",
    "horaSalida",
    "lugarSalida",
    "nombre"
})
public class SalidaTuristica {

    protected ActividadTuristica actividad;
    protected int cantidadMaxTuristas;
    protected double costoPorTurista;
    protected String fechaAlta;
    protected String fechaSalida;
    protected String horaSalida;
    protected String lugarSalida;
    protected String nombre;

    /**
     * Obtiene el valor de la propiedad actividad.
     * 
     * @return
     *     possible object is
     *     {@link ActividadTuristica }
     *     
     */
    public ActividadTuristica getActividad() {
        return actividad;
    }

    /**
     * Define el valor de la propiedad actividad.
     * 
     * @param value
     *     allowed object is
     *     {@link ActividadTuristica }
     *     
     */
    public void setActividad(ActividadTuristica value) {
        this.actividad = value;
    }

    /**
     * Obtiene el valor de la propiedad cantidadMaxTuristas.
     * 
     */
    public int getCantidadMaxTuristas() {
        return cantidadMaxTuristas;
    }

    /**
     * Define el valor de la propiedad cantidadMaxTuristas.
     * 
     */
    public void setCantidadMaxTuristas(int value) {
        this.cantidadMaxTuristas = value;
    }

    /**
     * Obtiene el valor de la propiedad costoPorTurista.
     * 
     */
    public double getCostoPorTurista() {
        return costoPorTurista;
    }

    /**
     * Define el valor de la propiedad costoPorTurista.
     * 
     */
    public void setCostoPorTurista(double value) {
        this.costoPorTurista = value;
    }

    /**
     * Obtiene el valor de la propiedad fechaAlta.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFechaAlta() {
        return fechaAlta;
    }

    /**
     * Define el valor de la propiedad fechaAlta.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFechaAlta(String value) {
        this.fechaAlta = value;
    }

    /**
     * Obtiene el valor de la propiedad fechaSalida.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFechaSalida() {
        return fechaSalida;
    }

    /**
     * Define el valor de la propiedad fechaSalida.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFechaSalida(String value) {
        this.fechaSalida = value;
    }

    /**
     * Obtiene el valor de la propiedad horaSalida.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getHoraSalida() {
        return horaSalida;
    }

    /**
     * Define el valor de la propiedad horaSalida.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setHoraSalida(String value) {
        this.horaSalida = value;
    }

    /**
     * Obtiene el valor de la propiedad lugarSalida.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getLugarSalida() {
        return lugarSalida;
    }

    /**
     * Define el valor de la propiedad lugarSalida.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setLugarSalida(String value) {
        this.lugarSalida = value;
    }

    /**
     * Obtiene el valor de la propiedad nombre.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Define el valor de la propiedad nombre.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNombre(String value) {
        this.nombre = value;
    }

}
