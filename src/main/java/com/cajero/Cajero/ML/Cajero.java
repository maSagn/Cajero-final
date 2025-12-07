
package com.cajero.Cajero.ML;

public class Cajero {
    
    private int Id;
    private String Tipo;
    private int Cantidad;
    private double Denominacion;

    public int getId() {
        return Id;
    }

    public void setId(int Id) {
        this.Id = Id;
    }
    
    public String getTipo() {
        return Tipo;
    }

    public void setTipo(String Tipo) {
        this.Tipo = Tipo;
    }

    public int getCantidad() {
        return Cantidad;
    }

    public void setCantidad(int Cantidad) {
        this.Cantidad = Cantidad;
    }

    public double getDenominacion() {
        return Denominacion;
    }

    public void setDenominacion(double Denominacion) {
        this.Denominacion = Denominacion;
    }
    
    
}
