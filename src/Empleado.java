public class Empleado {

        protected String nombre;

        protected int codigo;

        protected String tipo;



        public Empleado() {

        }



        public Empleado(String nombre, int codigo, String tipo) {

            this.nombre = nombre;

            this.codigo = codigo;

            this.tipo = tipo;

        }



        public void mostrarInfo() {

            System.out.println("\nInformacion del empleado");

            System.out.println("nombre: "+ nombre);

            System.out.println("codigo: "+ codigo);

            System.out.println("tipo: "+ tipo);

        }



        public double calcularSalario() {

            System.out.println("su salario es: ");

            return 0;

        }



    }

