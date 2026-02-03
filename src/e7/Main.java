package e7;

public class Main {
    public static void main(String[] args) {
        Jugador arrayJugadores[] = new Jugador[4];
        arrayJugadores[0] = new Jugador("Sergio", 0);
        arrayJugadores[1] = new Jugador("Martin", 100);
        arrayJugadores[2] = new Jugador("Johan",100);
        arrayJugadores[3] = new Jugador("Agustin",0);

        int contador = 0;
        for (int i = 0; i < 4; i++) {
            if (arrayJugadores[i].getHp() == 0){
                contador++;
            }
        }

        System.out.println("Cantidad de jugadores muertos: " + contador);

    }
}