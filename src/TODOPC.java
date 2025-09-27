package todopc;

import javax.swing.*;
import java.util.ArrayList;

public class TODOPC {
    private static ArrayList<Desktop> desktops = new ArrayList<>();
    private static ArrayList<Laptop> laptops = new ArrayList<>();
    private static ArrayList<Tablet> tablets = new ArrayList<>();

    public static void main(String[] args) {
        UIManager.put("OptionPane.cancelButtonText", "Cancelar");
        String[] menu = {"Registrar equipo", "Ver equipos", "Salir"};

        while (true) {
            int op = JOptionPane.showOptionDialog(null, "Seleccione una opción", "TODOPC",
                    JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, menu, menu[0]);

            if (op == 0) menuRegistrar();
            else if (op == 1) menuVer();
            else break;
        }
        JOptionPane.showMessageDialog(null, "¡Gracias por usar TODOPC!");
    }

    public static void menuRegistrar() {
        String[] opciones = {"Desktop", "Laptop", "Tablet", "Volver"};
        while (true) {
            int op = JOptionPane.showOptionDialog(null, "Registrar equipo", "TODOPC",
                    JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, opciones, opciones[0]);
            if (op == 0) {
                Desktop d = new Desktop();
                d.SetNuevoDesktop();
                desktops.add(d);
            } else if (op == 1) {
                Laptop l = new Laptop();
                l.SetNuevoLaptop();
                laptops.add(l);
            } else if (op == 2) {
                Tablet t = new Tablet();
                t.SetNuevoTablet();
                tablets.add(t);
            } else break;
        }
    }

    public static void menuVer() {
        String[] opciones = {"Desktop", "Laptop", "Tablet", "Volver"};
        while (true) {
            int op = JOptionPane.showOptionDialog(null, "Ver equipos", "TODOPC",
                    JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, opciones, opciones[0]);
            if (op == 0) verDesktops();
            else if (op == 1) verLaptops();
            else if (op == 2) verTablets();
            else break;
        }
    }

    private static void verDesktops() {
        if (desktops.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay desktops registradas.");
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (Desktop d : desktops) {
            sb.append(d.GetInfo()).append("\n\n");
        }
        JOptionPane.showMessageDialog(null, sb.toString());
    }

    private static void verLaptops() {
        if (laptops.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay laptops registradas.");
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (Laptop l : laptops) {
            sb.append(l.GetInfo()).append("\n\n");
        }
        JOptionPane.showMessageDialog(null, sb.toString());
    }

    private static void verTablets() {
        if (tablets.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay tablets registradas.");
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (Tablet t : tablets) {
            sb.append(t.GetInfo()).append("\n\n");
        }
        JOptionPane.showMessageDialog(null, sb.toString());
    }
}
