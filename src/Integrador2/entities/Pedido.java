package Integrador2.entities;

import Integrador2.enums.PedidoEnums;

import java.time.LocalDate;

public abstract class Pedido {

    protected LocalDate fecha;
    protected PedidoEnums.Estado estado;
    protected double total;
    protected PedidoEnums.FormaDePago formaDePago;

    //constructores
    public Pedido() {
    }

    public Pedido(LocalDate fecha, PedidoEnums.Estado estado, double total, PedidoEnums.FormaDePago formaDePago) {
        this.fecha = fecha;
        this.estado = estado;
        this.total = total;
        this.formaDePago = formaDePago;
    }

    //getters y setters
    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public PedidoEnums.Estado getEstado() {
        return estado;
    }

    public void setEstado(PedidoEnums.Estado estado) {
        this.estado = estado;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public PedidoEnums.FormaDePago getFormaDePago() {
        return formaDePago;
    }

    public void setFormaDePago(PedidoEnums.FormaDePago formaDePago) {
        this.formaDePago = formaDePago;
    }


    //metodos




}
