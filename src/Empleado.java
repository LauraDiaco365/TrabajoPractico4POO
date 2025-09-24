public class Empleado {
    private int id;
    private String nombre;
    private String puesto;
    private double salario;
    private double salarioAnterior;

    private static int totalEmpleados = 0;

    // Constructor completo
    public Empleado(int id, String nombre, String puesto, double salario) {
        this.id = id;
        this.nombre = nombre;
        this.puesto = puesto;
        this.salario = salario;
        this.salarioAnterior = salario;
        totalEmpleados++;
    }

    // Constructor parcial
    public Empleado(String nombre, String puesto) {
        totalEmpleados++;
        this.id = totalEmpleados;
        this.nombre = nombre;
        this.puesto = puesto;
        this.salario = 500000.0;
        this.salarioAnterior = salario;
    }

    // Métodos sobrecargados
    public void aumentarSalarioPorcentaje(double porcentaje) {
        double aumento = salario * (porcentaje / 100);
        aumentarSalarioMonto(aumento);
    }

    public void aumentarSalarioMonto(double monto) {
        salarioAnterior = salario;
        salario += monto;
    }

    // Método toString para mostrar información
    @Override
    public String toString() {
        String info = "Empleado [ID: " + id + ", Nombre: " + nombre + ", Puesto: " + puesto +
                      ", Salario actual: $" + salario;
        if (salarioAnterior != salario) {
            info += " (antes: $" + salarioAnterior + ")";
        }
        info += "]";
        return info;
    }

    // Método estático
    public static void mostrarTotalEmpleados() {
        System.out.println("Total de empleados creados: " + totalEmpleados);
    }

    // Getters y Setters
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getPuesto() { return puesto; }
    public double getSalario() { return salario; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setPuesto(String puesto) { this.puesto = puesto; }
    public void setSalario(double salario) {
        salarioAnterior = this.salario;
        this.salario = salario;
    }
}
