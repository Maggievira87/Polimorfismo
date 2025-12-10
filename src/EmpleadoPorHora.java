public class EmpleadoPorHora extends Empleado{
    private int horasTrabajadas;

    private double pagoHora;





    public EmpleadoPorHora(String nombre, int codigo, String tipo, int horasTrabajadas, double pagoHora) {

        super(nombre, codigo, tipo);

        this.horasTrabajadas = horasTrabajadas;

        this.pagoHora = pagoHora;

    }




    @Override

    public double calcularSalario(){

        double salario = horasTrabajadas * pagoHora;

        System.out.println("Su salario por horas es: "+salario);

        return salario;

    }



}
