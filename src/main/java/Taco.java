public static class Taco {
    public Taco(String softShell, String regular, boolean b) {
    }
}
public void setMeat(Meat meat) {
    this.meat = meat;
}
public enum Meat {
    CARNE_ASADA,
    POLLO,
    AL_PASTOR,
    CARNITAS,
    CHORIZO,
    PESCADO
}
private Meat meat;

public void setMeat(Meat meat) {
    this.meat = meat;
}

public Meat getMeat() {
    return meat;
}