import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// dennys silva
public class Main {

    public static void main(String[] args) {
        List<IAnimal> animales = new ArrayList<IAnimal>();
        Scanner scanner = new Scanner(System.in);
        int opc;

        do {
            System.out.println("\n1. agregar gato");
            System.out.println("2. agregar perro");
            System.out.println("3. mostrar animales");
            System.out.println("4. mostrar gatos");
            System.out.println("5. mostrar perros");
            System.out.println("6. salir");
            System.out.print("opcion: ");
            opc = scanner.nextInt();
            scanner.nextLine();

            switch (opc) {
                case 1:
                    System.out.print("nombre del gato: ");
                    String nombreGato = scanner.nextLine();
                    animales.add(new Gato(nombreGato));
                    System.out.println("gato agregado.");
                    break;

                case 2:
                    System.out.print("nombre del perro: ");
                    String nombrePerro = scanner.nextLine();
                    animales.add(new Perro(nombrePerro));
                    System.out.println("perro agregado.");
                    break;

                case 3:
                    if (animales.isEmpty()) {
                        System.out.println("no hay animales.");
                    } else {
                        System.out.println("todos los animales:");
                        for (IAnimal a : animales) {
                            Animal animal = (Animal) a;
                            System.out.println("- " + animal.getNombre() + " |" + animal.comunicarse());
                        }
                    }
                    break;

                case 4:
                    System.out.println("gatos:");
                    boolean hayGatos = false;
                    for (IAnimal a : animales) {
                        if (a instanceof Gato) {
                            Animal g = (Animal) a;
                            System.out.println("-" + g.getNombre() + " | " + g.comunicarse());
                            hayGatos = true;
                        }
                    }
                    if (!hayGatos) System.out.println("no hay gatos.");
                    break;

                case 5:
                    System.out.println("perros:");
                    boolean hayPerros = false;
                    for (IAnimal a : animales) {
                        if (a instanceof Perro) {
                            Animal p = (Animal) a;
                            System.out.println("-" + p.getNombre() + "| : " + p.comunicarse());
                            hayPerros = true;
                        }
                    }
                    if (!hayPerros) System.out.println("no hay perros.");
                    break;

                case 6:
                    System.out.println("saliendo");
                    break;

                default:
                    System.out.println("opcion invalida.");
            }

        } while (opc != 6);

        scanner.close();
    }
}