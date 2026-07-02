/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package principal;

/**
 *
 * @author Mauricio
 */
public class Agente {


    private String nombre;
    private String cedula;
    private String codigo;
    private String empresa;
    private String sucursal;
    private boolean vehiculo;

    public Agente(String nombre, String cedula, String codigo, String empresa, String sucursal, boolean vehiculo) {
        this.nombre = nombre;
        this.cedula = cedula;
        this.codigo = codigo;
        this.empresa = empresa;
        this.sucursal = sucursal;
        this.vehiculo = vehiculo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCedula() {
        return cedula;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getEmpresa() {
        return empresa;
    }

    public String getSucursal() {
        return sucursal;
    }

    public boolean isVehiculo() {
        return vehiculo;
    }
}

