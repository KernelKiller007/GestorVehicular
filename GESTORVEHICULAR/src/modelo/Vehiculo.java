/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package modelo;

/**
 *
 * @author maris
 */
import java.text.SimpleDateFormat;
import java.util.Date;

public class Vehiculo {
    private String modelo;
    private String placas;
    private String marca;
    private int añoFabricacion;
    private String tipoMotor;
    private int numeroPuertas;
    private String edicion;
    private Date fechaRegistro;

    public Vehiculo(String modelo, String placas, String marca, int añoFabricacion, 
                   String tipoMotor, int numeroPuertas, String edicion, Date fechaRegistro) {
        this.modelo = modelo;
        this.placas = placas;
        this.marca = marca;
        this.añoFabricacion = añoFabricacion;
        this.tipoMotor = tipoMotor;
        this.numeroPuertas = numeroPuertas;
        this.edicion = edicion;
        this.fechaRegistro = fechaRegistro;
    }

    // Getters
    public String getModelo() { return modelo; }
    public String getPlacas() { return placas; }
    public String getMarca() { return marca; }
    public int getAñoFabricacion() { return añoFabricacion; }
    public String getTipoMotor() { return tipoMotor; }
    public int getNumeroPuertas() { return numeroPuertas; }
    public String getEdicion() { return edicion; }
    public Date getFechaRegistro() { return fechaRegistro; }
    
    public String getFechaRegistroFormateada() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
        return sdf.format(fechaRegistro);
    }
    
    public String toQRData() {
        return "Modelo: " + modelo + "\n" +
               "Placas: " + placas + "\n" +
               "Marca: " + marca + "\n" +
               "Año: " + añoFabricacion + "\n" +
               "Motor: " + tipoMotor + "\n" +
               "Puertas: " + numeroPuertas + "\n" +
               "Edición: " + edicion + "\n" +
               "Ingreso: " + getFechaRegistroFormateada();
    }
}
