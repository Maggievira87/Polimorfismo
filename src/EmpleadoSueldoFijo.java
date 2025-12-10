public class EmpleadoSueldoFijo extends Empleado {

    private double SalarioBase;
    private int numMesTrabajados;
    private boolean tieneUniforme;

    public EmpleadoSueldoFijo(String nombre, int codigo, String tipo, double salarioBase, int numMesTrabajados, boolean tieneUniforme) {
        super(nombre,codigo, tipo);
        this.SalarioBase = salarioBase;
        this.numMesTrabajados = numMesTrabajados;
        this.tieneUniforme = tieneUniforme;
    }

    public double calcularSalario(){
        double salario = SalarioBase * numMesTrabajados;
        System.out.println("Su salario fijo es:" + salario);
        return salario;
    }
}
