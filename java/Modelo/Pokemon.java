package Modelo;

import java.util.List;
import java.util.Random;

public abstract class Pokemon {
    protected String nombre;
    protected int vidaMaxima;
    protected int vidaActual;
    protected List<Ataque> ataques;

    public Pokemon(String nombre, int vidaMaxima, List<Ataque> ataques) {
        this.nombre = nombre;
        this.vidaMaxima = vidaMaxima;
        this.vidaActual = vidaMaxima;
        this.ataques = ataques;
    }

    public String obtenerNombre() { return nombre; }
    public int obtenerVidaMaxima() { return vidaMaxima; }
    public int obtenerVidaActual() { return vidaActual; }
    public void recibirDaño(int daño) { vidaActual = Math.max(0, vidaActual - daño); }
    public boolean estaVivo() { return vidaActual > 0; }
    public List<Ataque> obtenerAtaques() { return ataques; }

    public Ataque obtenerAtaqueAleatorio() {
        Random random = new Random();
        return ataques.get(random.nextInt(ataques.size()));
    }
}