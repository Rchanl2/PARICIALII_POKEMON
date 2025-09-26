package Modelo;

import java.util.Arrays;

public class Bulbasaur extends Pokemon {
    public Bulbasaur() {
        super("Bulbasaur", 105, Arrays.asList(
                new Ataque("Placaje", 0.9, dmg -> dmg),
                new Ataque("Látigo Cepa", 0.85, dmg -> dmg + 7)
        ));
    }
}