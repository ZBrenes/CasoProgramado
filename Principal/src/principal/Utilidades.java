/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package principal;

/**
 *
 * @author Mauricio
 */
public class Utilidades {

    public static String obtenerNombreMes(int mes) {

        String nombreMes = "";

        if (mes == 1) {
            nombreMes = "Enero";
        } else if (mes == 2) {
            nombreMes = "Febrero";
        } else if (mes == 3) {
            nombreMes = "Marzo";
        } else if (mes == 4) {
            nombreMes = "Abril";
        } else if (mes == 5) {
            nombreMes = "Mayo";
        } else if (mes == 6) {
            nombreMes = "Junio";
        } else if (mes == 7) {
            nombreMes = "Julio";
        } else if (mes == 8) {
            nombreMes = "Agosto";
        } else if (mes == 9) {
            nombreMes = "Setiembre";
        } else if (mes == 10) {
            nombreMes = "Octubre";
        } else if (mes == 11) {
            nombreMes = "Noviembre";
        } else if (mes == 12) {
            nombreMes = "Diciembre";
        }

        return nombreMes;
    }
}
    
