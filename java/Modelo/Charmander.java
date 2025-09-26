package Modelo;

import java.util.Arrays;

public class Charmander extends Pokemon {
    public Charmander() {
        super("Charmander", 100, Arrays.asList(
                new Ataque("Arañazo", 0.9, dmg -> dmg),
                new Ataque("Ascuas", 0.8, dmg -> dmg + 10)
        ));
    }
}