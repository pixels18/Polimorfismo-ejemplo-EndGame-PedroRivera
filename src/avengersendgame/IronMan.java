package avengersendgame;

import java.awt.Color;
import java.awt.Graphics;

public class IronMan extends Avenger {

    public IronMan() {
        super("Iron Man");
    }

    @Override
    public void atacar() {
        System.out.println(nombre + " dispara rayos repulsores ⚡");
    }

    @Override
    public void dibujar(Graphics g, int x, int y) {

        g.setColor(Color.RED);
        g.fillRect(x+20, y, 40, 40);

        g.setColor(Color.YELLOW);
        g.fillRect(x+30, y+10, 20, 20);

        g.setColor(Color.RED);
        g.fillRect(x+10, y+40, 60, 50);

        g.setColor(Color.YELLOW);
        g.fillRect(x+20, y+90, 15, 40);
        g.fillRect(x+45, y+90, 15, 40);

        g.fillRect(x, y+45, 15, 35);
        g.fillRect(x+55, y+45, 15, 35);
    }
}
