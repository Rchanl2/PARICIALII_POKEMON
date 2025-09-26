package Modelo;

import java.util.Arrays;

public class Squirtle extends Pokemon {
    public Squirtle() {
        super("Squirtle", 110, Arrays.asList(
                new Ataque("Placaje", 0.9, dmg -> dmg),
                new Ataque("Pistola Agua", 0.85, dmg -> dmg + 8)
        ));
    }
}