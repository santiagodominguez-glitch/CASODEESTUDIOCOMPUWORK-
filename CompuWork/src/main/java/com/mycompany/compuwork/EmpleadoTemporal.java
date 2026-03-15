
package compuwork;

public class EmpleadoTemporal extends Empleado {

    private int mesesContrato;

    public EmpleadoTemporal(String nombre, String id, String genero, int edad, String fechaNacimiento,
                            String fechaIngreso, String telefono, String direccionDeResidencia,
                            int mesesContrato) {

        super(nombre, id, genero, edad, fechaNacimiento, fechaIngreso, "Temporal", telefono, direccionDeResidencia);
        this.mesesContrato = mesesContrato;
    }

    public int getMesesContrato() { return mesesContrato; }
    public void setMesesContrato(int mesesContrato) { this.mesesContrato = mesesContrato; }
}
