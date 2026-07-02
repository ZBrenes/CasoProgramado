/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package principal;

/**
 *
 * @author Mauricio
 */

public class Factura {


    private String cliente;
    private String cedulaCliente;
    private String codigoFactura;
    private double monto;
    private int mes;
    private int electricos;
    private int automotrices;
    private int construccion;

    public Factura(String cliente, String cedulaCliente, String codigoFactura, double monto,
            int mes, int electricos, int automotrices, int construccion) {

        this.cliente = cliente;
        this.cedulaCliente = cedulaCliente;
        this.codigoFactura = codigoFactura;
        this.monto = monto;
        this.mes = mes;
        this.electricos = electricos;
        this.automotrices = automotrices;
        this.construccion = construccion;
    }

    public double calcularComision() {

        double comision = 0;

        if (electricos > 0 && automotrices > 0 && construccion > 0) {
            comision = comision + (monto * 0.10);
        } else {

            if (electricos > 0) {
                if (electricos >= 3) {
                    comision = comision + (monto * 0.04);
                } else {
                    comision = comision + (monto * 0.02);
                }
            }

            if (automotrices > 0) {
                if (automotrices > 4) {
                    comision = comision + (monto * 0.04);
                } else {
                    comision = comision + (monto * 0.02);
                }
            }

            if (construccion > 0) {
                comision = comision + (monto * 0.08);
            }
        }

        if (monto > 50000) {
            comision = comision + (monto * 0.05);
        }

        return comision;
    }

    public int calcularPuntos() {

        int puntos = 0;

        if (electricos > 0 && automotrices > 0 && construccion > 0) {
            puntos = puntos + 3;
        } else {

            if (electricos > 0) {
                puntos = puntos + 1;
            }

            if (automotrices > 0) {
                puntos = puntos + 1;
            }

            if (construccion > 0) {
                puntos = puntos + 2;
            }
        }

        if (monto > 50000) {
            puntos = puntos + 1;
        }

        return puntos;
    }

    public double getMonto() {
        return monto;
    }

    public int getMes() {
        return mes;
    }
}