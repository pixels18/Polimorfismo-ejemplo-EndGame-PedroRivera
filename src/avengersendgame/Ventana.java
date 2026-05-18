package avengersendgame;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Ventana extends JFrame implements ActionListener {

    Avenger avengers[] = {
        new IronMan(),
        new Thor(),
        new CapitanAmerica(),
        new Hulk()
    };

    JButton boton1, boton2, boton3, boton4;

    String mensaje = "";

    PanelDibujo panel = new PanelDibujo();

    public Ventana() {

        setTitle("Avengers EndGame");
        setSize(950, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        panel.setBounds(0,0,950,600);
        add(panel);

        boton1 = new JButton("Iron Man");
        boton1.setBounds(80, 450, 150, 40);
        boton1.addActionListener(this);
        panel.add(boton1);

        boton2 = new JButton("Thor");
        boton2.setBounds(280, 450, 150, 40);
        boton2.addActionListener(this);
        panel.add(boton2);

        boton3 = new JButton("Capitan");
        boton3.setBounds(480, 450, 150, 40);
        boton3.addActionListener(this);
        panel.add(boton3);

        boton4 = new JButton("Hulk");
        boton4.setBounds(680, 450, 150, 40);
        boton4.addActionListener(this);
        panel.add(boton4);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if(e.getSource() == boton1) {
            avengers[0].atacar();
            mensaje = "Iron Man lanza rayos repulsores ⚡";
        }

        if(e.getSource() == boton2) {
            avengers[1].atacar();
            mensaje = "Thor usa el Stormbreaker 🔨⚡";
        }

        if(e.getSource() == boton3) {
            avengers[2].atacar();
            mensaje = "Capitan America lanza el escudo 🛡️";
        }

        if(e.getSource() == boton4) {
            avengers[3].atacar();
            mensaje = "Hulk aplasta todo 💥";
        }

        repaint();
    }

    class PanelDibujo extends JPanel {

        public PanelDibujo() {
            setLayout(null);
            setBackground(Color.BLACK);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 30));
            g.drawString("AVENGERS ENDGAME", 260, 50);

            int x = 80;

            for (Avenger a : avengers) {

                a.dibujar(g, x, 120);

                g.setColor(Color.WHITE);
                g.setFont(new Font("Arial", Font.BOLD, 18));
                g.drawString(a.getNombre(), x, 300);

                x += 200;
            }

            g.setColor(Color.YELLOW);
            g.setFont(new Font("Arial", Font.BOLD, 24));
            g.drawString(mensaje, 180, 380);
        }
    }
}