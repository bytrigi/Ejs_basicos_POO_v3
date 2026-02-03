package e6;

public class Jugador {
    private String name;
    private int hp;

    public String getName() {
        return name;
    }

    public int getHp() {
        return hp;
    }

    public Jugador(String inputName, int inputHP){
        this.name = inputName;
        this.hp = inputHP;
    }
}
