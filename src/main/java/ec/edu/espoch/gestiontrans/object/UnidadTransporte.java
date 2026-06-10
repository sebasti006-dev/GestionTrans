/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/licenseprivate default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.gestiontrans.object;

/**
 *
 * @author Sebas
 */
public abstract class UnidadTransporte {

    private String codigoU;
    private String marca;
    private String modelo;
    private int aFrabricacion;
    private float kilometraje;
    float costoBaseOperacion;

    public UnidadTransporte(String codigoU, String marca, String modelo, int aFrabricacion, float kilometraje, float costoBaseOperacion) {
        this.codigoU = codigoU;
        this.marca = marca;
        this.modelo = modelo;
        this.aFrabricacion = aFrabricacion;
        this.kilometraje = kilometraje;
        this.costoBaseOperacion = costoBaseOperacion;
    }

    public double calcularCostoOperativo(double valor) {

        return 0;
    }

    public void mostrarInfo() {

    }

}

