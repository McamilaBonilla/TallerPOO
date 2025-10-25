import java.util.Scanner;

public class Personaje {
    String nombre;
    Integer vida;
    Integer ataque;

    public Personaje(String nombre, Integer vida, Integer ataque) {
        this.nombre = nombre;
        this.vida = vida;
        this.ataque = ataque;
    }

    public void mostrarInformacion() {
        System.out.println(this.nombre);
        System.out.println("La vida del personaje es: " + this.vida);
        System.out.println();
    }

    public void atacar(Personaje objetivo, Integer poderAtaque) {
        objetivo.vida -= poderAtaque;
        if (objetivo.vida < 0) {
            objetivo.vida = 0;
        }
        System.out.println(this.nombre + " atacó a " + objetivo.nombre + " con " + poderAtaque + " puntos de poder. ");
        System.out.println(" Ahora " + objetivo.nombre + " tiene " + objetivo.vida + " de vida restante. ");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Integer vida1 = 100;
        Integer ataque1 = 0;
        Integer ataqueElegido;

        System.out.println("Introduce el nombre de tu personaje: ");
        String nombre1 = sc.nextLine();

        Personaje personaje1 = new Personaje(nombre1, vida1, ataque1);

        Personaje enemigo = new Personaje("enemigo", 100, 0);

        System.out.println("la batalla será entre: ");
        personaje1.mostrarInformacion();
        enemigo.mostrarInformacion();

        System.out.println("Mándale un ataque a tu enemigo, tienes 100 puntos de poder: ");
        ataqueElegido = sc.nextInt();

        personaje1.atacar(enemigo, ataqueElegido);

        sc.close();





    }
}
