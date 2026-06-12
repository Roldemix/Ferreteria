package com.ferremas.ferremas.DTO;

public class ClienteDiCoDTO {

    private String rutCliente;
    private String nombreCliente;
    private String apellidoCliente;
    private String correoCliente;

    private DireccionDTO direccion;

    // Getters y Setters
    public String getRutCliente() {
        return rutCliente;
    }

    public void setRutCliente(String rutCliente) {
        this.rutCliente = rutCliente;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getApellidoCliente() {
        return apellidoCliente;
    }

    public void setApellidoCliente(String apellidoCliente) {
        this.apellidoCliente = apellidoCliente;
    }

    public String getCorreoCliente() {
        return correoCliente;
    }

    public void setCorreoCliente(String correoCliente) {
        this.correoCliente = correoCliente;
    }

    public DireccionDTO getDireccion() {
        return direccion;
    }

    public void setDireccion(DireccionDTO direccion) {
        this.direccion = direccion;
    }

    public static class DireccionDTO {
        private String nombreCalle;
        private int numeracion;
        private String nombreComuna;

        // Getters y Setters
        public String getNombreCalle() {
            return nombreCalle;
        }

        public void setNombreCalle(String nombreCalle) {
            this.nombreCalle = nombreCalle;
        }

        public int getNumeracion() {
            return numeracion;
        }

        public void setNumeracion(int numeracion) {
            this.numeracion = numeracion;
        }

        public String getNombreComuna() {
            return nombreComuna;
        }

        public void setNombreComuna(String nombreComuna) {
            this.nombreComuna = nombreComuna;
        }
    }
}
