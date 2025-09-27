package todopc;

import javax.swing.JOptionPane;

public class Desktop extends todopc.Equipo {
    private int memoria;
    private int discoDuro;
    private String tarjetaGrafica;
    private String tamanioTorre;

    public Desktop() {
        InicializarEquipo();
        this.memoria = 0;
        this.discoDuro = 0;
        this.tarjetaGrafica = "";
        this.tamanioTorre = "";
    }

    public void SetNuevoDesktop() {
        SetNuevoEquipo();
        this.memoria = leerEntero("Memoria (GB)");
        this.discoDuro = leerEntero("Capacidad de disco duro (GB)");
        this.tarjetaGrafica = leerTextoDesktop("Tarjeta gráfica");
        this.tamanioTorre = leerTextoDesktop("Tamaño de la torre");
        JOptionPane.showMessageDialog(null, "Desktop guardado con éxito");
    }

    public String GetInfo() {
        String info = GetInfoEquipo();
        info += "\nMemoria: " + this.memoria + " GB";
        info += "\nCapacidad disco duro: " + this.discoDuro + " GB";
        info += "\nTarjeta gráfica: " + this.tarjetaGrafica;
        info += "\nTamaño torre: " + this.tamanioTorre;
        return info;
    }

    private int leerEntero(String mensaje) {
        boolean validate = true;
        int valor = 0;
        while (validate) {
            try {
                valor = Integer.parseInt(JOptionPane.showInputDialog(mensaje));
                validate = false;
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Ingrese un valor entero válido");
            }
        }
        return valor;
    }

    private String leerTextoDesktop(String mensaje) {
        String value = "";
        boolean validate = true;
        while (validate) {
            value = JOptionPane.showInputDialog(mensaje);

            if (value != null && !value.trim().isEmpty()) {
                validate = false;
            } else {
                JOptionPane.showMessageDialog(null, "No se permite valor en blanco.");
            }
        }
        return value;
    }

}



