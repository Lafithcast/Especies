/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package especies;

import javax.swing.JOptionPane;

/**
 *
 * @author lcast
 */
public class SistemaGestion {

    EspecieMarina especies[] = new EspecieMarina[20];
    int cont = 0;

    public void agregar() {
        if (cont == especies.length) {
            JOptionPane.showMessageDialog(null, "Ya no se pueden agregar más");
            return;
        }

        int codigo = Integer.parseInt(JOptionPane.showInputDialog("Código: "));
        String nombreCientifico = JOptionPane.showInputDialog("Nombre científico: ");
        String nombreComun = JOptionPane.showInputDialog("Nombre común: ");
        double promedio = Double.parseDouble(JOptionPane.showInputDialog("Promedio longitud en centimetros: "));

        String[] opcion = {"Pez", "Molusco", "Crustáceo", "Mamífero Marino", "Cnidario"};
        int s = JOptionPane.showOptionDialog(null, "Clasificación:", "Elegir", 0, 0, null, opcion, opcion[0]);
        String clas = opcion[s];

        especies[cont] = new EspecieMarina(codigo, nombreCientifico, nombreComun, promedio, clas);
        cont++;
        JOptionPane.showMessageDialog(null, "Agregado!");
    }

    public void mostrar() {
        if (cont == 0) {
            JOptionPane.showMessageDialog(null, "No hay especies");
            return;
        }
        String texto = "";
        for (int i = 0; i < cont; i++) {
            texto += especies[i].toString() + "\n";
        }
        JOptionPane.showMessageDialog(null, texto);
    }

    public void buscar() {
        String[] opcion = {"Por código", "Por nombre"};
        int s = JOptionPane.showOptionDialog(null, "Buscar por: ", "Buscar", 0, 0, null, opcion, opcion[0]);
        boolean encontrado = false;

        if (s == 0) {
            int c = Integer.parseInt(JOptionPane.showInputDialog("Código: "));
            for (int i = 0; i < cont; i++) {
                if (especies[i].getCodigo() == c) {
                    JOptionPane.showMessageDialog(null, especies[i].toString());
                    encontrado = true;
                    break;
                }
            }
        } else {
            String nombreC = JOptionPane.showInputDialog("Nombre científico: ");
            for (int i = 0; i < cont; i++) {
                if (especies[i].getNombreCientifico().equalsIgnoreCase(nombreC)) {
                    JOptionPane.showMessageDialog(null, especies[i].toString());
                    encontrado = true;
                    break;
                }
            }
        }

        if (!encontrado) {
            JOptionPane.showMessageDialog(null, "No se encontró");
        }
    }

    public void editar() {
        int c = Integer.parseInt(JOptionPane.showInputDialog("Código a editar: "));
        int pos = -1;
        for (int i = 0; i < cont; i++) {
            if (especies[i].getCodigo() == c) {
                pos = i;
                break;
            }
        }

        if (pos == -1) {
            JOptionPane.showMessageDialog(null, "No existe");
            return;
        }

        String[] op = {"Nombre científico", "Nombre común", "Longitud", "Clasificación"};
        int s = JOptionPane.showOptionDialog(null, "Editar:", "Editar", 0, 0, null, op, op[0]);

        if (s == 0) {
            especies[pos].setNombreCientifico(JOptionPane.showInputDialog("Nuevo nombre científico: "));
        } else if (s == 1) {
            especies[pos].setNombreComun(JOptionPane.showInputDialog("Nuevo nombre común: "));
        } else if (s == 2) {
            especies[pos].setPromedioLongitud(Double.parseDouble(JOptionPane.showInputDialog("Nueva longitud: ")));
        } else if (s == 3) {
            String[] clasificacion = {"Pez", "Molusco", "Crustáceo", "Mamífero Marino", "Cnidario"};
            int ss = JOptionPane.showOptionDialog(null, "Clasificación:", "Elegir", 0, 0, null, clasificacion, clasificacion[0]);
            especies[pos].setClasificacion(clasificacion[ss]);
        }

        JOptionPane.showMessageDialog(null, "Editado!");
    }

    public void reporte() {
        int pez = 0, mol = 0, cru = 0, mam = 0, cni = 0;
        for (int i = 0; i < cont; i++) {
            String c = especies[i].getClasificacion();
            if (c.equals("Pez")) pez++;
            else if (c.equals("Molusco")) mol++;
            else if (c.equals("Crustáceo")) cru++;
            else if (c.equals("Mamífero Marino")) mam++;
            else if (c.equals("Cnidario")) cni++;
        }

        String especies = "\nPeces: " + pez + "\nMoluscos: " + mol + "\nCrustáceos: " + cru + "\nMamíferos: " + mam + "\nCnidarios: " + cni;
        JOptionPane.showMessageDialog(null, especies);
    }
  }

