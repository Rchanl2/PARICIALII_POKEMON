package Modelo;

import java.util.Arrays;

public class Pikachu extends Pokemon {
    public Pikachu() {
        super("Pikachu", 95, Arrays.asList(
                new Ataque("Impactrueno", 0.9, dmg -> dmg + 5),
                new Ataque("Ataque Rápido", 0.95, dmg -> dmg)
        ));
    }
}