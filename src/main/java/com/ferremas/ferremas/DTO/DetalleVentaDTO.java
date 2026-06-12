
package com.ferremas.ferremas.DTO;

public class DetalleVentaDTO {
    private int idDetalle;
    private int cantidad;

    // Venta
    private String fechaVenta;
    private String tipoDocumento;

    // Cliente
    private String nombreCompletoCliente;
    private String rutCliente;
    private String direccionCliente;

    // Empleado
    private String nombreCompletoEmpleado;
    private String rutEmpleado;
    private String cargoEmpleado;

    // Producto
    private String nombreProducto;
    private String categoria;

    public DetalleVentaDTO() {
    }

    public DetalleVentaDTO(int idDetalle, int cantidad, String fechaVenta, String tipoDocumento, String nombreCompletoCliente, String rutCliente, String direccionCliente, String nombreCompletoEmpleado, String rutEmpleado, String cargoEmpleado, String nombreProducto, String categoria) {
        this.idDetalle = idDetalle;
        this.cantidad = cantidad;
        this.fechaVenta = fechaVenta;
        this.tipoDocumento = tipoDocumento;
        this.nombreCompletoCliente = nombreCompletoCliente;
        this.rutCliente = rutCliente;
        this.direccionCliente = direccionCliente;
        this.nombreCompletoEmpleado = nombreCompletoEmpleado;
        this.rutEmpleado = rutEmpleado;
        this.cargoEmpleado = cargoEmpleado;
        this.nombreProducto = nombreProducto;
        this.categoria = categoria;
    }

    public int getIdDetalle() {
        return idDetalle;
    }

    public void setIdDetalle(int idDetalle) {
        this.idDetalle = idDetalle;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public String getFechaVenta() {
        return fechaVenta;
    }

    public void setFechaVenta(String fechaVenta) {
        this.fechaVenta = fechaVenta;
    }

    public String getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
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

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
    
}
