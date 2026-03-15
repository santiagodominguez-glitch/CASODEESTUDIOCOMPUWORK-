package compuwork;

public class ReporteDesempeno {

    private Empleado empleado;
    private int productividad;
    private int trabajoEquipo;
    private int puntualidad;

    public ReporteDesempeno(Empleado empleado, int productividad, int trabajoEquipo, int puntualidad) {
        this.empleado = empleado;
        this.productividad = productividad;
        this.trabajoEquipo = trabajoEquipo;
        this.puntualidad = puntualidad;
    }

    public double calcularPromedio() {
        return (productividad + trabajoEquipo + puntualidad) / 3.0;
    }

    public void generarReporte() {
        try {
            if (empleado == null) {
                throw new Exception("No se puede generar reporte sin empleado");
            }

            System.out.println("===== REPORTE DE DESEMPEÑO =====");
            System.out.println("Empleado: " + empleado.getNombre());
            System.out.println("Departamento: " + empleado.getDepartamentoTrabajo().getNombreDepartamento());
            System.out.println("Productividad: " + productividad);
            System.out.println("Trabajo en equipo: " + trabajoEquipo);
            System.out.println("Puntualidad: " + puntualidad);
            System.out.println("Promedio: " + calcularPromedio());

        } catch (Exception e) {
            System.out.println("Error al generar reporte: " + e.getMessage());
        }
    }
}
