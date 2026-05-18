package avengersendgame;

import java.awt.Color;
import java.awt.Graphics;

public class CapitanAmerica extends Avenger {

    public CapitanAmerica() {
        super("Capitan America");
    }

    @Override
    public void atacar() {
        System.out.println(nombre + " lanza el escudo 🛡️");
    }

    @Override
    public void dibujar(Graphics g, int x, int y) {

        g.setColor(Color.BLUE);
        g.fillRect(x+20, y, 40, 40);

        g.setColor(Color.BLUE);
        g.fillRect(x+10, y+40, 60, 50);

        g.setColor(Color.WHITE);
        g.fillRect(x+25, y+50, 30, 10);

        g.setColor(Color.BLUE);
        g.fillRect(x+20, y+90, 15, 40);
        g.fillRect(x+45, y+90, 15, 40);

        g.setColor(Color.RED);
        g.fillOval(x+65, y+40, 40, 40);

        g.setColor(Color.WHITE);
        g.fillOval(x+75, y+50, 20, 20);
    }
}