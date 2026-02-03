package e8;

public class Main {
    public static void main(String[] args) {
        Jugador arrayJugadores[] = new Jugador[4];
        arrayJugadores[0] = new Jugador("Sergio", 0);
        arrayJugadores[1] = new Jugador("Martin", 100);
        arrayJugadores[2] = new Jugador("Johan",100);
        arrayJugadores[3] = new Jugador("Agustin",0);

        for (int i = 0; i < 4; i++) {
            System.out.println("Vida de " + arrayJugadores[i].getName() + " antnes de recibir danio: " + arrayJugadores[i].getHp());
        }

        for (int i = 0; i < 4; i++) {
            arrayJugadores[i].recibirDanio();
        }

        System.out.println();

        for (int i = 0; i < 4; i++) {
            System.out.println("Vida de " + arrayJugadores[i].getName() + " despues de recibir danio: " + arrayJugadores[i].getHp());
        }

    }
}