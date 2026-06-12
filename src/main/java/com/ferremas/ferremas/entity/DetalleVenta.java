
    package com.ferremas.ferremas.entity;


    import jakarta.persistence.Entity;
    import jakarta.persistence.GeneratedValue;
    import jakarta.persistence.GenerationType;
    import jakarta.persistence.Id;
    import jakarta.persistence.JoinColumn;
    import jakarta.persistence.ManyToOne;
    import jakarta.persistence.Table;

    @Entity
    @Table(name="Detalle_Venta")
    public class DetalleVenta {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private int idDetalle;
        private int cantidad;   
        @ManyToOne
        @JoinColumn(name = "id_venta")
        private Venta idventa;
        @ManyToOne
        @JoinColumn(name = "id_producto")
        private Producto idproducto;


        public DetalleVenta() {
        }

    public DetalleVenta(int idDetalle, int cantidad, Venta idventa, Producto idproducto) {
        this.idDetalle = idDetalle;
        this.cantidad = cantidad;
        this.idventa = idventa;
        this.idproducto = idproducto;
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

    public Venta getIdventa() {
        return idventa;
    }

    public void setIdventa(Venta idventa) {
        this.idventa = idventa;
    }

    public Producto getIdproducto() {
        return idproducto;
    }

    public void setIdproducto(Producto idproducto) {
        this.idproducto = idproducto;
    }

    

    }
