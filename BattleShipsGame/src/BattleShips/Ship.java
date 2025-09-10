package BattleShips;

//parent class for the different ship types with basic methods
public abstract class Ship {
    
    //attributes for the different properties of a ship
    private final String name;
    private final int length;
    private String symbol;

    //constructor for instantiating a ship object
    public Ship(String name, int length, String symbol) {
        this.name = name;
        this.length = length;
        this.symbol = symbol;
    }

    //accessor(getter) methods that return the ships' name, length and symbol respectively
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

//==============================================================================
//================================END OF FILE===================================
//==============================================================================
