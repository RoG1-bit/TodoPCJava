package todopc;

import javax.swing.JOptionPane;

public abstract class Equipo {
    private String fabricante;
    private String modelo;
    private String microprocesador;

    public Equipo() {
        this.fabricante = "";
        this.modelo = "";
        this.microprocesador = "";
    }

    public void InicializarEquipo() {
        this.fabricante = "";
        this.modelo = "";
        this.microprocesador = "";
    }

    public void SetNuevoEquipo() {
        this.fabricante = leerTexto("Fabricante");
        this.modelo = leerTexto("Modelo");
        this.microprocesador = leerTexto("Microprocesador");
    }

    protected String leerTexto(String mensaje) {
        String s = "";
        boolean validate = true;
        while (validate) {
            s = JOptionPane.showInputDialog(mensaje);
            if (s != null && !s.trim().equals("")) {
                validate = false;
            } else {
                JOptionPane.showMessageDialog(null, "No se permite valor en blanco.");
            }
        }
        return s;
    }

    public String GetInfoEquipo() {
        return "Fabricante: " + this.fabricante +
                "\nModelo: " + this.modelo +
                "\nMicroprocesador: " + this.microprocesador;
    }
}
