package compuwork;

public class DiagramaClases {

    public static void main(String[] args) {

        try {

            Departamento sistemas = new Departamento("Sistemas", "D01");
            Departamento.agregarDepartamento(sistemas);

            EmpleadoPermanente emp1 = new EmpleadoPermanente(
                    "Pepito Perez",
                    "101",
                    "Masculino",
                    30,
                    "10/05/1995",
                    "01/02/2023",
                    "3001234567",
                    "Caldas",
                    3500000
            );

            Empleado.agregarEmpleado(emp1);

            sistemas.asignarEmpleado(emp1);

            ReporteDesempeno reporte = new ReporteDesempeno(emp1, 90, 85, 95);

            reporte.generarReporte();

        } catch (Exception e) {
            System.out.println("Error del sistema: " + e.getMessage());
        }

    }
}
