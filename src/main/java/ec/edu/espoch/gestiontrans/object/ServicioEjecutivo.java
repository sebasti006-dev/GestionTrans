/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.gestiontrans.object;

/**
 *
 * @author Sebas
 */
public class ServicioEjecutivo extends UnidadTransporte {

    private int viajesDiarios;
    private double consumoCombustible;

    public ServicioEjecutivo(String codigoU, String marca, String modelo, int aFrabricacion, float kilometraje, float costoBaseOperacion) {
        super(codigoU, marca, modelo, aFrabricacion, kilometraje, costoBaseOperacion);
    }

    public double costoBaseOperacion() {

        return 0;
    }

    @Override
    public void mostrarInfo() {

    }

}
