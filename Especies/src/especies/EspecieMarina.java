/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package especies;

/**
 *
 * @author lcast
 */
public class EspecieMarina {
       
    private int codigo;
    private String nombreCientifico;
    private String nombreComun;
    private double promedioLongitud;
    private String clasificacion; // en lugar de enum

    public EspecieMarina() {
    }
    public EspecieMarina(int codigo, String nombreCientifico, String nombreComun, double promedioLongitud, String clasificacion) {
        this.codigo = codigo;
        this.nombreCientifico = nombreCientifico;
        this.nombreComun = nombreComun;
        this.promedioLongitud = promedioLongitud;
        this.clasificacion = clasificacion;
    }


    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNombreCientifico() {
        return nombreCientifico;
    }

    public void setNombreCientifico(String nombreCientifico) {
        this.nombreCientifico = nombreCientifico;
    }

    public String getNombreComun() {
        return nombreComun;
    }

    public void setNombreComun(String nombreComun) {
        this.nombreComun = nombreComun;
    }

    public double getPromedioLongitud() {
        return promedioLongitud;
    }

    public void setPromedioLongitud(double promedioLongitud) {
        this.promedioLongitud = promedioLongitud;
    }

    public String getClasificacion() {
        return clasificacion;
    }

    public void setClasificacion(String clasificacion) {
        this.clasificacion = clasificacion;
    }

    
    @Override
    public String toString() {
        return "EspecieMarina{" + "codigo= " + codigo + ", nombreCientifico= " + nombreCientifico + ", nombreComun= " + nombreComun + ", promedioLongitud= " + promedioLongitud + ", clasificacion= " + clasificacion + '}';
    }
}