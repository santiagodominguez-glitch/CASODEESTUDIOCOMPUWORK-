
package compuwork;

import java.util.ArrayList;

public class Empleado extends Persona {

    private String fechaIngreso;
    private String tipoEmpleado;
    private String telefono;
    private String direccionDeResidencia;
    private Departamento departamentoTrabajo;

    private static ArrayList<Empleado> listaEmpleados = new ArrayList<>();

    public Empleado(String nombre, String id, String genero, int edad, String fechaNacimiento,
                    String fechaIngreso, String tipoEmpleado, String telefono, String direccionDeResidencia) {

        super(nombre, id, genero, edad, fechaNacimiento);
        this.fechaIngreso = fechaIngreso;
        this.tipoEmpleado = tipoEmpleado;
        this.telefono = telefono;
        this.direccionDeResidencia = direccionDeResidencia;
    }

    public String getFechaIngreso() { return fechaIngreso; }
    public void setFechaIngreso(String fechaIngreso) { this.fechaIngreso = fechaIngreso; }

    public String getTipoEmpleado() { return tipoEmpleado; }
    public void setTipoEmpleado(String tipoEmpleado) { this.tipoEmpleado = tipoEmpleado; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getDireccionDeResidencia() { return direccionDeResidencia; }
    public void setDireccionDeResidencia(String direccionDeResidencia) { this.direccionDeResidencia = direccionDeResidencia; }

    public Departamento getDepartamentoTrabajo() { return departamentoTrabajo; }
    public void setDepartamentoTrabajo(Departamento departamentoTrabajo) { this.departamentoTrabajo = departamentoTrabajo; }

    public static void agregarEmpleado(Empleado e) { listaEmpleados.add(e); }
    public static ArrayList<Empleado> getListaEmpleados() { return listaEmpleados; }

    public static void eliminarEmpleado(String id) {
        listaEmpleados.removeIf(emp -> emp.getId().equals(id));
    }
}
