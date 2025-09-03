package BattleShips;

public abstract class Ship {

    private final String name;
    private final int length;
    private int health;
    private String symbol;

    public Ship(String name, int length, String symbol) {
        this.name = name;
        this.length = length;
        this.health = length;
        this.symbol = symbol;
    }

    public String getName(){
        return this.name;
    }

    public int getLength(){
        return this.length;
    }

    public int getHealth(){
        return this.health;
    }

    public String getSymbol(){
        return this.symbol;
    }

    public int takeHit(){
        this.health--;

        return this.health;
    }
}
