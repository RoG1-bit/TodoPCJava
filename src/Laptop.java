package todopc;

import javax.swing.JOptionPane;

public class Laptop extends Equipo {
    private int memoria;
    private int discoDuro;
    private double tamanioPantalla;

    public Laptop() {
        InicializarEquipo();
        this.memoria = 0;
        this.discoDuro = 0;
        this.tamanioPantalla = 0.00;
    }

    public void SetNuevoLaptop() {
        SetNuevoEquipo();
        this.memoria = leerEntero("Memoria (GB)");
        this.discoDuro = leerEntero("Capacidad de disco duro (GB)");
        this.tamanioPantalla = leerDouble("Tamaño de pantalla (pulgadas)");
        JOptionPane.showMessageDialog(null, "Laptop guardada con éxito");
    }

    public String GetInfo() {
        String info = GetInfoEquipo();
        info += "\nMemoria: " + this.memoria + " GB";
        info += "\nCapacidad disco duro: " + this.discoDuro + " GB";
        info += "\nTamaño pantalla: " + this.tamanioPantalla + "\"";
        return info;
    }

    private int leerEntero(String mensaje) {
        while (true) {
            try {
                return Integer.parseInt(JOptionPane.showInputDialog(mensaje));
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Ingrese un valor entero válido");
            }
        }
    }

    private double leerDouble(String mensaje) {
        while (true) {
            try {
                return Double.parseDouble(JOptionPane.showInputDialog(mensaje));
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Ingrese un valor decimal válido");
            }
        }
    }
}
