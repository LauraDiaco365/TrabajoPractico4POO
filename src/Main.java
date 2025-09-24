public class Main {
    public static void main(String[] args) {
        Empleado e1 = new Empleado(101, "Laura Diaco", "Analista de Datos", 55000.0);
        Empleado e2 = new Empleado("Carlos Méndez", "Desarrollador");
        Empleado e3 = new Empleado("Sofía Torres", "Diseñadora UX");

        System.out.println("// Información inicial");
        System.out.println(e1);
        System.out.println(e2);
        System.out.println(e3);

        System.out.println("\n// Aumentamos salario por porcentaje");
        e1.aumentarSalarioPorcentaje(10);
        System.out.println(e1);

        System.out.println("\n// Aumentamos salario por monto fijo");
        e2.aumentarSalarioMonto(5000);
        System.out.println(e2);

        System.out.println("\n// Total de empleados");
        Empleado.mostrarTotalEmpleados();
    }
}
