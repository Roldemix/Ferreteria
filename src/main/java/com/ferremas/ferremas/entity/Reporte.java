    
package com.ferremas.ferremas.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="Reporte")
public class Reporte {
    @Id
    private int idReporte;
    private String tipoReporte;
    @ManyToOne
    @JoinColumn(name="id_empleado", nullable = false)
    @JsonIgnoreProperties("Empleado")
    private Empleado idEmpleado;
    public Reporte() {
    }

    public Reporte(int idReporte, String tipoReporte, Empleado idEmpleado) {
        this.idReporte = idReporte;
        this.tipoReporte = tipoReporte;
        this.idEmpleado = idEmpleado;
    }

    public int getIdReporte() {
        return idReporte;
    }

    public void setIdReporte(int idReporte) {
        this.idReporte = idReporte;
    }

    public String getTipoReporte() {
        return tipoReporte;
    }

    public void setTipoReporte(String tipoReporte) {
        this.tipoReporte = tipoReporte;
    }

    public Empleado getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(Empleado idEmpleado) {
        this.idEmpleado = idEmpleado;
    }
    
    
    
}
