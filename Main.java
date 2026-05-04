import Vistas.vista_ticket;
import Vistas.vista_voleto;

import javax.swing.*;

public class Main extends JFrame {
public static void main() {
//vista_voleto vista=new vista_voleto();
vista_ticket vista=new vista_ticket();
vista.setVisible(true);
vista.setSize(10,10);
vista.setDefaultCloseOperation(EXIT_ON_CLOSE);
}
}

