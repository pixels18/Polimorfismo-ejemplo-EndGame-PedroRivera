package avengersendgame;

import java.awt.Color;
import java.awt.Graphics;

public class Hulk extends Avenger {

    public Hulk() {
        super("Hulk");
    }

    @Override
    public void atacar() {
        System.out.println(nombre + " aplasta todo 💥");
    }

    @Override
    public void dibujar(Graphics g, int x, int y) {

        g.setColor(Color.GREEN);
        g.fillRect(x+20, y, 40, 40);

        g.setColor(Color.GREEN);
        g.fillRect(x+10, y+40, 60, 60);

        g.setColor(new Color(80,0,80));
        g.fillRect(x+20, y+100, 15, 30);
        g.fillRect(x+45, y+100, 15, 30);

        g.setColor(Color.GREEN);
        g.fillRect(x, y+45, 15, 40);
        g.fillRect(x+55, y+45, 15, 40);
    }
}