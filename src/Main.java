public class Main {

    public static void main(String[] args) {

        Empleado empleado1 = new EmpleadoSueldoFijo("luis", 2546,"A sueldo fijo",500000,3,true);

        Empleado empleado2 = new EmpleadoPorHora("Carlos", 8975,"Por horas", 80, 50000);

        Empleado empleado3 = new EmpleadoSueldoFijo("Luz", 6972, "A sueldo fijo", 700000,5, false);

        Empleado empleado4 = new EmpleadoPorHora("Mateo",7846,"Por horas", 48,30000);



        empleado1.mostrarInfo();

        empleado1.calcularSalario();



        empleado2.mostrarInfo();

        empleado2.calcularSalario();



        empleado3.mostrarInfo();

        empleado3.calcularSalario();



        empleado4.mostrarInfo();

        empleado4.calcularSalario();

    }

}



