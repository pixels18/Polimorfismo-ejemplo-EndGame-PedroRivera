package avengersendgame;

import java.awt.Color;
import java.awt.Graphics;

public class Thor extends Avenger {

    public Thor() {
        super("Thor");
    }

    @Override
    public void atacar() {
        System.out.println(nombre + " usa el Stormbreaker 🔨⚡");
    }

    @Override
    public void dibujar(Graphics g, int x, int y) {

        g.setColor(Color.GRAY);
        g.fillRect(x+20, y, 40, 40);

        g.setColor(Color.BLACK);
        g.fillRect(x+10, y+40, 60, 50);

        g.setColor(Color.BLUE);
        g.fillRect(x+20, y+50, 40, 15);

        g.setColor(Color.BLACK);
        g.fillRect(x+20, y+90, 15, 40);
        g.fillRect(x+45, y+90, 15, 40);

        g.setColor(new Color(139,69,19));
        g.fillRect(x+70, y+20, 10, 60);

        g.setColor(Color.LIGHT_GRAY);
        g.fillRect(x+60, y+10, 30, 20);
    }
}