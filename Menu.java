import java.util.Scanner;
import java.util.Stack;

public class Menu {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        //  m permite usar los métodos (ValidarEntero, llenarPila, etc).
        Metodos m = new Metodos();

        Stack<Integer> pila = new Stack<>();

        // Controla el ciclo (si el programa sigue o se detiene).
        boolean seguir = true;
        // opt guarda la opción del menú.
        // numero guarda números para modificar o eliminar.
        int opt = 0, numero = 0;

        // Mientras seguir sea true, el menú se repite.
        while (seguir) {
            System.out.println("Bienvenido a la segunda unidad de nacho lee");
            System.out.println("Donde mi mamá me mima es más díficil");
            System.out.println("¿Qué desea realizar?");
            System.out.println("1) Llenar la Pila");
            System.out.println("2) Mostrar la Pila");
            System.out.println("3) Modificar la Pila");
            System.out.println("4) Eliminar");
            System.out.println("5) Salir");

            // El usuario escribe un número, se valida que sea entero y se gaurda en opt.
            opt = m.ValidarEntero(sc);

            // Decide qué hacer según lo que eligió el usuario.
            switch (opt) {
                case 1:
                    pila = m.LlenarPila(pila);
                    break;
                case 2:
                    m.Mostrar(pila);
                    break;
                case 3:
                     // Pide el número que quieres modificar.
                    numero = m.PedirDato(1);
                    // Llama al método que lo cambia en la pila.
                    pila = m.ModificarPila(pila, numero);
                    break;
                case 4:
                    numero = m.PedirDato(3);
                    break;
                case 5:
                    System.out.println("Gracias por venir");
                    seguir = false;
                    break;

                default:
                    System.out.println("El número debe ser de 1 a 5.");
                    break;
            }

        }
    }
}