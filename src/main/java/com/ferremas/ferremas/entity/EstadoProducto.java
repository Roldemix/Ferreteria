
package com.ferremas.ferremas.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="Estado_Producto")
public class EstadoProducto {
    @Id
    private int idEstado;
    private boolean  entregado;
    @ManyToOne
    @JoinColumn(name = "id_venta", nullable = false)
    @JsonIgnoreProperties("Venta")
    private Venta idVenta;

    public EstadoProducto() {
    }

    public EstadoProducto(int idEstado, boolean entregado, Venta idVenta) {
        this.idEstado = idEstado;
        this.entregado = entregado;
        this.idVenta = idVenta;
    }

    public int getIdEstado() {
        return idEstado;
    }

    public void setIdEstado(int idEstado) {
        this.idEstado = idEstado;
    }

    public boolean isEntregado() {
        return entregado;
    }

    public void setEntregado(boolean entregado) {
        this.entregado = entregado;
    }

    public Venta getIdVenta() {
        return idVenta;
    }

    public void setIdVenta(Venta idVenta) {
        this.idVenta = idVenta;
    }

    

   
    
    
    }

    
    
   
