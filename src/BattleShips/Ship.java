package BattleShips;

public abstract class Ship {

    private final String name;
    private final int length;
    private int health;

    public Ship(String name, int length) {
        this.name = name;
        this.length = length;
        this.health = length;
    }



}
