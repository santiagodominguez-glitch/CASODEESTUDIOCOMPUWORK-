
package compuwork;

import java.util.ArrayList;

public class Departamento {

    private String nombreDepartamento;
    private String codigo;

    private ArrayList<Empleado> empleados = new ArrayList<>();
    private static ArrayList<Departamento> listaDepartamentos = new ArrayList<>();

    public Departamento(String nombreDepartamento, String codigo) {
        this.nombreDepartamento = nombreDepartamento;
        this.codigo = codigo;
    }

    public String getNombreDepartamento() { return nombreDepartamento; }
    public void setNombreDepartamento(String nombreDepartamento) { this.nombreDepartamento = nombreDepartamento; }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public ArrayList<Empleado> getEmpleados() { return empleados; }

    public static void agregarDepartamento(Departamento d) { listaDepartamentos.add(d); }
    public static ArrayList<Departamento> getListaDepartamentos() { return listaDepartamentos; }

    public void asignarEmpleado(Empleado e) throws Exception {
        if (e == null) {
            throw new Exception("Empleado no válido");
        }
        empleados.add(e);
        e.setDepartamentoTrabajo(this);
    }
}
