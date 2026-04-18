/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ups.edu.entities;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 *
 * @author Xavier Tacuri
 */
@Entity
@Table(name = "tb_producto")
@NamedQueries({
    @NamedQuery(name = "Producto.findAll", query = "SELECT p FROM Producto p"),
    @NamedQuery(name = "Producto.findByIdPr", query = "SELECT p FROM Producto p WHERE p.idPr = :idPr"),
    @NamedQuery(name = "Producto.findByMarcaPr", query = "SELECT p FROM Producto p WHERE p.marcaPr = :marcaPr"),
    @NamedQuery(name = "Producto.findByModeloPr", query = "SELECT p FROM Producto p WHERE p.modeloPr = :modeloPr"),
    @NamedQuery(name = "Producto.findByCantidadPr", query = "SELECT p FROM Producto p WHERE p.cantidadPr = :cantidadPr"),
    @NamedQuery(name = "Producto.findByPrecioPr", query = "SELECT p FROM Producto p WHERE p.precioPr = :precioPr"),
    @NamedQuery(name = "Producto.findByColorPr", query = "SELECT p FROM Producto p WHERE p.colorPr = :colorPr"),
    @NamedQuery(name = "Producto.findByMaterialPr", query = "SELECT p FROM Producto p WHERE p.materialPr = :materialPr")})
public class Producto implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "id_pr")
    private Integer idPr;
    @Basic(optional = false)
    @Column(name = "marca_pr")
    private String marcaPr;
    @Basic(optional = false)
    @Column(name = "modelo_pr")
    private String modeloPr;
    @Basic(optional = false)
    @Column(name = "cantidad_pr")
    private int cantidadPr;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @Column(name = "precio_pr")
    private BigDecimal precioPr;
    @Column(name = "color_pr")
    private String colorPr;
    @Column(name = "material_pr")
    private String materialPr;
    @JoinColumn(name = "id_cat", referencedColumnName = "id_cat")
    @ManyToOne
    private Categoria idCat;

    public Producto() {
    }

    public Producto(Integer idPr) {
        this.idPr = idPr;
    }

    public Producto(Integer idPr, String marcaPr, String modeloPr, int cantidadPr, BigDecimal precioPr) {
        this.idPr = idPr;
        this.marcaPr = marcaPr;
        this.modeloPr = modeloPr;
        this.cantidadPr = cantidadPr;
        this.precioPr = precioPr;
    }

    public Integer getIdPr() {
        return idPr;
    }

    public void setIdPr(Integer idPr) {
        this.idPr = idPr;
    }

    public String getMarcaPr() {
        return marcaPr;
    }

    public void setMarcaPr(String marcaPr) {
        this.marcaPr = marcaPr;
    }

    public String getModeloPr() {
        return modeloPr;
    }

    public void setModeloPr(String modeloPr) {
        this.modeloPr = modeloPr;
    }

    public int getCantidadPr() {
        return cantidadPr;
    }

    public void setCantidadPr(int cantidadPr) {
        this.cantidadPr = cantidadPr;
    }

    public BigDecimal getPrecioPr() {
        return precioPr;
    }

    public void setPrecioPr(BigDecimal precioPr) {
        this.precioPr = precioPr;
    }

    public String getColorPr() {
        return colorPr;
    }

    public void setColorPr(String colorPr) {
        this.colorPr = colorPr;
    }

    public String getMaterialPr() {
        return materialPr;
    }

    public void setMaterialPr(String materialPr) {
        this.materialPr = materialPr;
    }

    public Categoria getIdCat() {
        return idCat;
    }

    public void setIdCat(Categoria idCat) {
        this.idCat = idCat;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idPr != null ? idPr.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Producto)) {
            return false;
        }
        Producto other = (Producto) object;
        if ((this.idPr == null && other.idPr != null) || (this.idPr != null && !this.idPr.equals(other.idPr))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "ups.edu.entities.Producto[ idPr=" + idPr + " ]";
    }
    
}
