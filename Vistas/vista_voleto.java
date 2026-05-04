package Vistas;

import javax.swing.*;
import java.awt.*;

public class vista_voleto extends JFrame {
    public vista_voleto() {

        JComponent panel = new JPanel(new FlowLayout());
        panel.setSize(40,40);
        JComboBox metodo_de_pago = new JComboBox();
        metodo_de_pago.addItem("Efectivo");
        metodo_de_pago.addItem("Targeta");
        metodo_de_pago.addItem("Yape");
        panel.add(metodo_de_pago,BorderLayout.CENTER);

        JButton imprimir_ticket=new JButton();
        imprimir_ticket.setText("Imprimir ticket");
        panel.add(imprimir_ticket,BorderLayout.SOUTH);
        add(panel);
    }
}
