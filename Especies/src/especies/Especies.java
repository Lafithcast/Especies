/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package especies;

import javax.swing.JOptionPane;

/**
 *
 * @author lcast
 */
public class Especies {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        SistemaGestion sis = new SistemaGestion();
        int op = 0;
        
        while (op != 5) {
            String[] menu = {"Agregar", "Mostrar", "Buscar", "Editar", "Reporte", "Salir"};
            op = JOptionPane.showOptionDialog(null, "Menú principal", "Sistema especies marinas",
                    0, 0, null, menu, menu[0]);
            if (op == 0) {
                sis.agregar();
            } else if (op == 1) {
                sis.mostrar();
            } else if (op == 2) {
                sis.buscar();
            } else if (op == 3) {
                sis.editar();
            } else if (op == 4) {
                sis.reporte();
            } else if (op == 5 || op == JOptionPane.CLOSED_OPTION) {
                JOptionPane.showMessageDialog(null, "Bye.");
                break;
            }
        }
    }
 }
