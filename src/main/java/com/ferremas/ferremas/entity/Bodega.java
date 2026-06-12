package com.ferremas.ferremas.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;



@Entity
@Table(name="Bodega")
public class Bodega {
    @Id
    private int idBodega;
    @ManyToOne
    @JoinColumn(name="id_producto", nullable = false)
    @JsonIgnoreProperties("Producto")
    private Producto idProducto;
    @ManyToOne
    @JoinColumn(name="id_categoria", nullable = false)
    @JsonIgnoreProperties("Categoria")
    private Categoria idCategoria;
    @ManyToOne
    @JoinColumn(name="id_empleado", nullable = false)
    @JsonIgnoreProperties("Empleado")
    private Empleado idEmpleado;
    @ManyToOne
    @JoinColumn(name="id_direccion", nullable = false)
    @JsonIgnoreProperties("Direccion")
    private Direccion idDireccion;

    public Bodega() {
    }
   
    
    public Bodega(int idBodega, Producto idProducto, Categoria idCategoria, Empleado idEmpleado, Direccion idDireccion) {
        this.idBodega = idBodega;
        this.idProducto = idProducto;
        this.idCategoria = idCategoria;
        this.idEmpleado = idEmpleado;
        this.idDireccion = idDireccion;
    }

    public int getIdBodega() {
        return idBodega;
    }

    public void setIdBodega(int idBodega) {
        this.idBodega = idBodega;
    }

    public Producto getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(Producto idProducto) {
        this.idProducto = idProducto;
    }

    public Categoria getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(Categoria idCategoria) {
        this.idCategoria = idCategoria;
    }

    public Empleado getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(Empleado idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public Direccion getIdDireccion() {
        return idDireccion;
    }

    public void setIdDireccion(Direccion idDireccion) {
        this.idDireccion = idDireccion;
    }

   
    
    
    
}
