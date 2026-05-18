package avengersendgame;

import java.awt.Color;
import java.awt.Graphics;

public abstract class Avenger {

    protected String nombre;

    public Avenger(String nombre) {
        this.nombre = nombre;
    }

    public abstract void atacar();

    public abstract void dibujar(Graphics g, int x, int y);

    public String getNombre() {
        return nombre;
    }
}