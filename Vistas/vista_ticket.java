package Vistas;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class vista_ticket extends JFrame {
    public vista_ticket() {
        JComponent panel = new JPanel(new FlowLayout());

        JLabel titulo = new JLabel(" Tickets y Productos");
        JLabel entrada = new JLabel("Entrada general");
        JTextArea costo_entrada = new JTextArea("S/. 0.00");
        JButton agregar = new JButton("Agregar");

        panel.add(titulo);
        panel.add(entrada);
        panel.add(costo_entrada);
        panel.add(agregar);

        add(panel);


        agregar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.out.printf("a");

            }
        });
    }

}
