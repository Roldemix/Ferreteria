
package com.ferremas.ferremas.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="Despacho")
public class Despacho {
    @Id
    private int idDespacho;
    private String tipoDespacho;
    private String detalleDespacho;
    @ManyToOne
    @JoinColumn(name = "id_Direccion", nullable = false)
    @JsonIgnoreProperties("Direccion")
    private Direccion idDireccion;
    @ManyToOne
    @JoinColumn(name="id_producto", nullable = false)
    @JsonIgnoreProperties("Producto")
    private Producto idProducto;
    


    public Despacho() {
    }

    public Despacho(int idDespacho, String tipoDespacho, String detalleDespacho, Direccion idDireccion, Producto idProducto) {
        this.idDespacho = idDespacho;
        this.tipoDespacho = tipoDespacho;
        this.detalleDespacho = detalleDespacho;
        this.idDireccion = idDireccion;
        this.idProducto = idProducto;
    }

    public Producto getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(Producto idProducto) {
        this.idProducto = idProducto;
    }

   

    public int getIdDespacho() {
        return idDespacho;
    }

    public void setIdDespacho(int idDespacho) {
        this.idDespacho = idDespacho;
    }

    public String getTipoDespacho() {
        return tipoDespacho;
    }

    public void setTipoDespacho(String tipoDespacho) {
        this.tipoDespacho = tipoDespacho;
    }

    public String getDetalleDespacho() {
        return detalleDespacho;
    }

    public void setDetalleDespacho(String detalleDespacho) {
        this.detalleDespacho = detalleDespacho;
    }

    public Direccion getIdDireccion() {
        return idDireccion;
    }

    public void setIdDireccion(Direccion idDireccion) {
        this.idDireccion = idDireccion;
    }

   
    
    
}
