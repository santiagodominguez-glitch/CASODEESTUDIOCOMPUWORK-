package compuwork;

public class EmpleadoPermanente extends Empleado {

    private double salario;

    public EmpleadoPermanente(String nombre, String id, String genero, int edad, String fechaNacimiento,
                              String fechaIngreso, String telefono, String direccionDeResidencia,
                              double salario) {

        super(nombre, id, genero, edad, fechaNacimiento, fechaIngreso, "Permanente", telefono, direccionDeResidencia);
        this.salario = salario;
    }

    public double getSalario() { return salario; }
    public void setSalario(double salario) { this.salario = salario; }
}
