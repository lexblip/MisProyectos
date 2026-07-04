public class App {
    public static void main(String[] args) throws Exception {
       	


       Lista<String> alumnos = new ArrayList<>();

       System.out.println("--- Probando nuestro ArrayList ---");


      
       alumnos.agregarFinal("Carlos");
       alumnos.agregarFinal("Ana");
       alumnos.agregarInicio("Luis"); // Luis debería quedar al principio
       alumnos.agregarPosicion("Sofia", 1); // Sofia entra en la posición 1



       
       System.out.println("Total de alumnos: " + alumnos.numElementos()); // Debería decir 4       
       System.out.println("\nLista de alumnos inscritos:");

       for (String alumno : alumnos) {

           System.out.println("- " + alumno);

       }



       
       System.out.println("\nEl alumno en la posición 2 es: " + alumnos.consultar(2));
 

       
       String eliminado = alumnos.eliminarElementoInicio();
       System.out.println("Se eliminó al primero: " + eliminado);
        
       System.out.println("Total después de eliminar: " + alumnos.numElementos());
    }
}
