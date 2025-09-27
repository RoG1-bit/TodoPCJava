package todopc;

import javax.swing.JOptionPane;

public class Tablet extends todopc.Equipo {
    private double tamanioPantalla;
    private String tipoPantalla;
    private int tamanioMemoria;
    private String sistemaOperativo;

    public Tablet() {
        InicializarEquipo();
        this.tamanioPantalla = 0.00;
        this.tipoPantalla = "";
        this.tamanioMemoria = 0;
        this.sistemaOperativo = "";
    }

    public void SetNuevoTablet() {
        SetNuevoEquipo();
        this.tamanioPantalla = leerDouble("Tamaño diagonal de pantalla (pulgadas)");
        this.tipoPantalla = leerTexto("Tipo de pantalla Capacitiva/Resistiva");
        this.tamanioMemoria = leerEntero("Tamaño de memoria NAND (GB)");
        this.sistemaOperativo = leerTexto("Sistema Operativo");
        JOptionPane.showMessageDialog(null, "Tablet guardada con éxito");
    }

    public String GetInfo() {
        String info = GetInfoEquipo();
        info += "\nTamaño pantalla: " + this.tamanioPantalla + "\"";
        info += "\nTipo pantalla: " + this.tipoPantalla;
        info += "\nMemoria NAND: " + this.tamanioMemoria + " GB";
        info += "\nSistema Operativo: " + this.sistemaOperativo;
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
