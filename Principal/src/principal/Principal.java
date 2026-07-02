/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package principal;

/**
 *
 * @author Mauricio
 */
public class Principal {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        

        String nombre = javax.swing.JOptionPane.showInputDialog("Nombre del agente:");
        String cedula = javax.swing.JOptionPane.showInputDialog("Cédula del agente:");
        String codigo = javax.swing.JOptionPane.showInputDialog("Código del agente:");
        String empresa = javax.swing.JOptionPane.showInputDialog("Nombre de la empresa:");
        String sucursal = javax.swing.JOptionPane.showInputDialog("Sucursal:");

        int opVehiculo = javax.swing.JOptionPane.showConfirmDialog(null, "¿Tiene vehículo propio?");
        boolean vehiculo = false;

        if (opVehiculo == javax.swing.JOptionPane.YES_OPTION) {
            vehiculo = true;
        }

        Agente agente = new Agente(nombre, cedula, codigo, empresa, sucursal, vehiculo);

        double totalVentas = 0;
        double totalComisiones = 0;
        int totalPuntos = 0;
        int cantidadFacturas = 0;
        int mes = 0;
        String nombreMes = "";

        int continuar;

        do {

            String cliente = javax.swing.JOptionPane.showInputDialog("Nombre del cliente:");
            String cedulaCliente = javax.swing.JOptionPane.showInputDialog("Cédula del cliente:");
            String codigoFactura = javax.swing.JOptionPane.showInputDialog("Código de factura:");

            double monto = Double.parseDouble(
                    javax.swing.JOptionPane.showInputDialog("Monto de la factura:")
            );

            do {
                mes = Integer.parseInt(
                        javax.swing.JOptionPane.showInputDialog("Mes de la factura 1-12:")
                );

                if (mes < 1 || mes > 12) {
                    javax.swing.JOptionPane.showMessageDialog(null, "Mes inválido.");
                }

            } while (mes < 1 || mes > 12);

            nombreMes = Utilidades.obtenerNombreMes(mes);

            int electricos = Integer.parseInt(
                    javax.swing.JOptionPane.showInputDialog("Cantidad de productos eléctricos:")
            );

            int automotrices = Integer.parseInt(
                    javax.swing.JOptionPane.showInputDialog("Cantidad de productos automotrices:")
            );

            int construccion = Integer.parseInt(
                    javax.swing.JOptionPane.showInputDialog("Cantidad de productos construcción:")
            );

            Factura factura = new Factura(cliente, cedulaCliente, codigoFactura, monto, mes,
                    electricos, automotrices, construccion);

            totalVentas = totalVentas + factura.getMonto();
            totalComisiones = totalComisiones + factura.calcularComision();
            totalPuntos = totalPuntos + factura.calcularPuntos();
            cantidadFacturas = cantidadFacturas + 1;

            continuar = javax.swing.JOptionPane.showConfirmDialog(null, "¿Desea ingresar otra factura?");

        } while (continuar == javax.swing.JOptionPane.YES_OPTION);

        boolean bonoExtra = false;

        if (cantidadFacturas > 3 || totalVentas > 300000) {
            totalComisiones = totalComisiones + 20000;
            bonoExtra = true;
        }

        String mensaje = "";

        mensaje = mensaje + "El Agente Vendedor " + agente.getNombre();
        mensaje = mensaje + " código: " + agente.getCodigo();
        mensaje = mensaje + " en el mes de " + nombreMes + ".\n\n";

        mensaje = mensaje + "Vendió un total de " + totalVentas + " en facturas\n";
        mensaje = mensaje + "Obtuvo un total en comisiones de " + totalComisiones + "\n";

        if (bonoExtra == true) {
            mensaje = mensaje + "El agente vendedor sí logró el objetivo de llegar al BONO EXTRA.\n";
        } else {
            mensaje = mensaje + "El agente vendedor no logró el objetivo de llegar al BONO EXTRA.\n";
        }

        mensaje = mensaje + "Puntos obtenidos por el vendedor: " + totalPuntos + "\n";

        if (agente.isVehiculo()) {
            mensaje = mensaje + "El Agente Vendedor sí cuenta con vehículo propio\n";
        } else {
            mensaje = mensaje + "El Agente Vendedor no cuenta con vehículo propio\n";
        }

        mensaje = mensaje + "Sucursal: " + agente.getSucursal();

        javax.swing.JOptionPane.showMessageDialog(null, mensaje);
    }
}

