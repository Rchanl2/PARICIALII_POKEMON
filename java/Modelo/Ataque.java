package Modelo;

import Excepciones.AtaqueFallidoException;

import java.util.Random;
import java.util.function.IntUnaryOperator;

public class Ataque {
    private String nombre;
    private double precision;
    private IntUnaryOperator reglaDeDaño;

    public Ataque(String nombre, double precision, IntUnaryOperator reglaDeDaño) {
        this.nombre = nombre;
        this.precision = precision;
        this.reglaDeDaño = reglaDeDaño;
    }

    public String obtenerNombre() {
        return nombre;
    }

    public int ejecutar(int dañoBase) throws AtaqueFallidoException {
        Random random = new Random();
        if (random.nextDouble() > precision) {
            throw new AtaqueFallidoException(nombre + " falló!");
        }
        return reglaDeDaño.applyAsInt(dañoBase);
    }
}