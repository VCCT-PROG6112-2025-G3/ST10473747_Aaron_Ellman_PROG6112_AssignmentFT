package BattleShips;

public abstract class Ship {

    private final String name;
    private final int length;
    private String symbol;

    public Ship(String name, int length, String symbol) {
        this.name = name;
        this.length = length;
        this.symbol = symbol;
    }

    public String getName(){
        return this.name;
    }

    public int getLength(){
        return this.length;
    }

    public String getSymbol(){
        return this.symbol;
    }

}
