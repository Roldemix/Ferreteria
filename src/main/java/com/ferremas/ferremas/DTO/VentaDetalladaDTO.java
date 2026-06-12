package com.ferremas.ferremas.DTO;


public class VentaDetalladaDTO {
    // Venta
    private String tipoDocumento;
    private String fechaVenta;
    private int totalVenta;

    // Cliente
    private String nombreCompletoCliente;
    private String rutCliente;
    private String direccionCliente;

    // Empleado
    private String nombreCompletoEmpleado;
    private String rutEmpleado;
    private String cargoEmpleado;

    // Producto y detalle
    private String producto;
    private int cantidad;

    public VentaDetalladaDTO() {
    }

    public VentaDetalladaDTO(String tipoDocumento, String fechaVenta, int totalVenta, String nombreCompletoCliente, String rutCliente, String direccionCliente, String nombreCompletoEmpleado, String rutEmpleado, String cargoEmpleado, String producto, int cantidad) {
        this.tipoDocumento = tipoDocumento;
        this.fechaVenta = fechaVenta;
        this.totalVenta = totalVenta;
        this.nombreCompletoCliente = nombreCompletoCliente;
        this.rutCliente = rutCliente;
        this.direccionCliente = direccionCliente;
        this.nombreCompletoEmpleado = nombreCompletoEmpleado;
        this.rutEmpleado = rutEmpleado;
        this.cargoEmpleado = cargoEmpleado;
        this.producto = producto;
        this.cantidad = cantidad;
    }

    public String getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public String getFechaVenta() {
        return fechaVenta;
    }

    public void setFechaVenta(String fechaVenta) {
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

    public String getProducto() {
        return producto;
    }

    public void setProducto(String producto) {
        this.producto = producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    
    
}


