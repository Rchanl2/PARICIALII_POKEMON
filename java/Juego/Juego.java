package Juego;

import Modelo.*;
import Excepciones.*;

import java.util.*;
import java.util.stream.Collectors;

public class Juego {
    private static final Scanner scanner = new Scanner(System.in);
    private static final List<Pokemon> todosLosPokemons = Arrays.asList(
            new Charmander(), new Squirtle(), new Bulbasaur(), new Pikachu()
    );

    private static List<String> registroBatalla = new ArrayList<>();
    private static List<Integer> daños = new ArrayList<>();

    public static void main(String[] args) {
        System.out.println("¡Bienvenido al mini-juego Pokémon!");
        System.out.print("Ingresa tu nombre: ");
        String nombreJugador = scanner.nextLine();

        Pokemon pokemonJugador = elegirPokemon();
        Pokemon pokemonCpu = elegirPokemonCpu(pokemonJugador);

        System.out.println("\nHas elegido a " + pokemonJugador.obtenerNombre() + ". La CPU eligió a " + pokemonCpu.obtenerNombre() + "\n");

        batalla(nombreJugador, pokemonJugador, pokemonCpu);
        mostrarResumen();
    }

    private static Pokemon elegirPokemon() {
        while (true) {
            System.out.println("Elige tu Pokémon:");
            for (int i = 0; i < todosLosPokemons.size(); i++) {
                System.out.println((i + 1) + ". " + todosLosPokemons.get(i).obtenerNombre());
            }
            try {
                int eleccion = Integer.parseInt(scanner.nextLine());
                if (eleccion < 1 || eleccion > todosLosPokemons.size()) {
                    throw new OpcionInvalidaException("Opción inválida.");
                }
                return todosLosPokemons.get(eleccion - 1);
            } catch (NumberFormatException | OpcionInvalidaException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static Pokemon elegirPokemonCpu(Pokemon pokemonJugador) {
        Random rand = new Random();
        List<Pokemon> opciones = todosLosPokemons.stream()
                .filter(p -> !p.obtenerNombre().equals(pokemonJugador.obtenerNombre()))
                .collect(Collectors.toList());
        return opciones.get(rand.nextInt(opciones.size()));
    }

    private static void batalla(String nombreJugador, Pokemon jugador, Pokemon cpu) {
        Random rand = new Random();

        while (jugador.estaVivo() && cpu.estaVivo()) {
            System.out.println("\nTurno de " + nombreJugador);
            for (int i = 0; i < jugador.obtenerAtaques().size(); i++) {
                System.out.println((i + 1) + ". " + jugador.obtenerAtaques().get(i).obtenerNombre());
            }

            Ataque ataqueElegido;
            try {
                int eleccion = Integer.parseInt(scanner.nextLine());
                ataqueElegido = jugador.obtenerAtaques().get(eleccion - 1);
            } catch (Exception e) {
                System.out.println("Selección inválida, usaré el primer ataque.");
                ataqueElegido = jugador.obtenerAtaques().get(0);
            }

            try {
                int daño = ataqueElegido.ejecutar(20);
                cpu.recibirDaño(daño);
                daños.add(daño);
                registroBatalla.add(nombreJugador + " usó " + ataqueElegido.obtenerNombre() + " e hizo " + daño + " de daño!");
            } catch (AtaqueFallidoException e) {
                registroBatalla.add(nombreJugador + ": " + e.getMessage());
            }

            if (!cpu.estaVivo()) break;

            Ataque ataqueCpu = cpu.obtenerAtaqueAleatorio();
            try {
                int daño = ataqueCpu.ejecutar(20);
                jugador.recibirDaño(daño);
                daños.add(daño);
                registroBatalla.add("CPU usó " + ataqueCpu.obtenerNombre() + " e hizo " + daño + " de daño!");
            } catch (AtaqueFallidoException e) {
                registroBatalla.add("CPU: " + e.getMessage());
            }

            System.out.println(jugador.obtenerNombre() + " HP: " + jugador.obtenerVidaActual() + ", " + cpu.obtenerNombre() + " HP: " + cpu.obtenerVidaActual());
        }

        if (!jugador.estaVivo() && !cpu.estaVivo()) {
            System.out.println("\n¡Empate!");
        } else if (jugador.estaVivo()) {
            System.out.println("\n¡Ganaste!");
        } else {
            System.out.println("\n¡La CPU ganó!");
        }
    }

    private static void mostrarResumen() {
        System.out.println("\n--- Resumen de la batalla ---");
        registroBatalla.forEach(System.out::println);

        System.out.println("\nTop 3 golpes más fuertes:");
        daños.stream().sorted(Comparator.reverseOrder()).limit(3).forEach(System.out::println);

        double promedio = daños.stream().mapToInt(Integer::intValue).average().orElse(0);
        System.out.println("Promedio de daño: " + promedio);
    }
}
