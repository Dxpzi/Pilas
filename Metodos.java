import java.util.Scanner;
import java.util.Stack;

public class Metodos {

    Scanner sc = new Scanner(System.in);

    // Método que valida que el usuario ingrese un número entero.
    public int ValidarEntero(Scanner sc) {
    // Mientras NO sea un entero…
        while (!sc.hasNextInt()) {
            System.out.println("Por favor digite un número");
            // Limpia Buffer
            sc.nextLine();
        }
        return sc.nextInt();
    }

    public Double ValidarDecimal(Scanner sc) {

         // Verifica si es decimal.
        while (!sc.hasNextDouble()) {
            System.out.println("Por favor digite un número");
            // Limpia Buffer
            sc.nextLine();
        }
        return sc.nextDouble();
    }

    public int ValidarRango(int n1, int n2, int numero) {
        
        // Crea un objeto de la misma clase (para usar otros métodos).
        Metodos m = new Metodos();
        while (numero < n1 || numero > n2) {
            System.out.println("Por favor ingrese un rango de: " + n1 + "hasta" + n2);
            // Llama al método ValidarEntero y guarda el resultado en la variable número.
            numero = m.ValidarEntero(sc);
        }
        return numero;
    }
    // Aparece dos veces, pero con funciones diferentes. 
    // Stack<Integer> Es el tipo de dato que el método devuelve, este método retorna una pila de enteros.
    // Stack<Integer> p Es el tipo de dato que recibe el método, p es una pila de enteros que entra al método.
    public Stack<Integer> LlenarPila(Stack<Integer> p) {

        Metodos m = new Metodos();
        // Controla el ciclo (seguir o parar).
        boolean bandera = true;
        // Opción del usuario
        int opt = 0;

        while (bandera) {
            // Pide un número y lo mete en la pila (push).
            System.out.println("Ingrese el número");
            p.push(m.ValidarEntero(sc));

            System.out.println("¿Desea ingresar más registros? 1) Sí, 2) No");
            opt = m.ValidarEntero(sc);
            opt = m.ValidarRango(1, 2, opt);

            if (opt == 2){
                bandera = false;
            }
        }
        return p;
    }

    public void Mostrar(Stack<Integer> p) {

        System.out.println(p);
    }
    // Pide un dato dependiendo de la opción
    public int PedirDato(int opt) {

        Metodos m = new Metodos();

    // Evalúa el valor de opt.
        switch (opt) {
            case 1:
                System.out.println("Ingrese el número a modificar");
                opt = m.ValidarEntero(sc);
                break;
            case 2:
                System.out.println("Ingrese el nuevo número modificado");    
                opt = m.ValidarEntero(sc);
                break;

            default:
                System.out.println("Ingrese el número a eliminar");
                opt = m.ValidarEntero(sc);
                break;
        }
        return opt;
    }

    public Stack<Integer> ModificarPila(Stack<Integer> p, int numero) {

        // Crea una pila auxiliar.
        Stack<Integer> AuxP = new Stack<>();

        Metodos m = new Metodos();

        // Guarda el tamaño de la pila
        int n = p.size();
        // n es la cantidad de elementos que tiene la pila
        // .size sirve para saber cuántos elementos hay

        // Recorre toda la pila.
        for (int i = 0; i < n; i++) {

            // Mira el número de arriba (sin sacarlo).
            if (p.peek().equals(numero)) {

                p.pop();// lo elimina.
                AuxP.push(m.PedirDato(2)); // mete el nuevo valor.

            // Si no coincide, solo lo pasa a la pila auxiliar
            } else {
                AuxP.push(p.pop());
            }
        }
        // Devuelve los datos a la pila original.
        for (int i = 0; i < n; i++) {
            p.push(AuxP.pop());
        }
        // Retorna la pila modificada.
        return p;
    
    }

}
    