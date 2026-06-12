package com.ferremas.ferremas.DTO;

import java.time.LocalDate;

public class VentaDTO {
    private int idVenta;
    private String tipoDocumento;
    private LocalDate fechaVenta;
    private int totalVenta;

    // Datos cliente
    private String nombreCompletoCliente;
    private String rutCliente;
    private String direccionCliente;

    // Datos empleado
    private String nombreCompletoEmpleado;
    private String rutEmpleado;
    private String cargoEmpleado;

    // Producto
    private String nombreProducto;

    public VentaDTO(int idVenta, String tipoDocumento, LocalDate fechaVenta, int totalVenta,
                    String nombreCompletoCliente, String rutCliente, String direccionCliente,
                    String nombreCompletoEmpleado, String rutEmpleado, String cargoEmpleado,
                    String nombreProducto) {
        this.idVenta = idVenta;
        this.tipoDocumento = tipoDocumento;
        this.fechaVenta = fechaVenta;
        this.totalVenta = totalVenta;
        this.nombreCompletoCliente = nombreCompletoCliente;
        this.rutCliente = rutCliente;
        this.direccionCliente = direccionCliente;
        this.nombreCompletoEmpleado = nombreCompletoEmpleado;
        this.rutEmpleado = rutEmpleado;
        this.cargoEmpleado = cargoEmpleado;
        this.nombreProducto = nombreProducto;
    }

    public int getIdVenta() {
        return idVenta;
    }

    public void setIdVenta(int idVenta) {
        this.idVenta = idVenta;
    }

    public String getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public LocalDate getFechaVenta() {
        return fechaVenta;
    }

    public void setFechaVenta(LocalDate fechaVenta) {
        this.fechaVenta = fechaVenta;
    }

    public int getTotalVenta() {
        return totalVenta;
    }

    public void setTotalVenta(int totalVenta) {
        this.totalVenta = totalVenta;
    }

    public String getNombreCompletoCliente() {
        return nombreCompletoCliente;
    }

    public void setNombreCompletoCliente(String nombreCompletoCliente) {
        this.nombreCompletoCliente = nombreCompletoCliente;
    }

    public String getRutCliente() {
        return rutCliente;
    }

    public void setRutCliente(String rutCliente) {
        this.rutCliente = rutCliente;
    }

    public String getDireccionCliente() {
        return direccionCliente;
    }

    public void setDireccionCliente(String direccionCliente) {
        this.direccionCliente = direccionCliente;
    }

    public String getNombreCompletoEmpleado() {
        return nombreCompletoEmpleado;
    }

    public void setNombreCompletoEmpleado(String nombreCompletoEmpleado) {
        this.nombreCompletoEmpleado = nombreCompletoEmpleado;
    }

    public String getRutEmpleado() {
        return rutEmpleado;
    }

    public void setRutEmpleado(String rutEmpleado) {
        this.rutEmpleado = rutEmpleado;
    }

    public String getCargoEmpleado() {
        return cargoEmpleado;
    }

    public void setCargoEmpleado(String cargoEmpleado) {
        this.cargoEmpleado = cargoEmpleado;
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public void setNombreProducto(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }

    
}
