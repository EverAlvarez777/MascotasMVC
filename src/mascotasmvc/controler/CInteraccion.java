/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mascotasmvc.controler;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.DefaultListModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import mascotasmvc.model.Mascota;
import mascotasmvc.model.MascotaDAO;
import mascotasmvc.view.VInteractuar;

/**
 *
 * @author Acer
 */
public class CInteraccion implements ActionListener {

    VInteractuar vistainteraccion;
    MascotaDAO daomascota;

    public CInteraccion(VInteractuar vistainteraccion, MascotaDAO daomascota) {
        this.vistainteraccion = vistainteraccion;
        this.daomascota = daomascota;

        this.vistainteraccion.getBtnAlimentar().addActionListener(this);
        this.vistainteraccion.getBtnEliminar().addActionListener(this);
        this.vistainteraccion.getBtnJugar().addActionListener(this);
        this.vistainteraccion.getListMascotas().addListSelectionListener(
                evt -> seleccionarLista(evt));

    }

    public void llenarListaMascotas() {
        DefaultListModel<Mascota> modelo = new DefaultListModel<>();
        for (Mascota m : daomascota.consultarMascotas()) {
            modelo.addElement(m);
        }
        vistainteraccion.getListMascotas().setModel(modelo);
    }

    public void seleccionarLista(javax.swing.event.ListSelectionEvent evt) {
        if (!evt.getValueIsAdjusting()) {
            Mascota seleccionada = (Mascota) vistainteraccion.getListMascotas().getSelectedValue();
            if (seleccionada != null) {
                vistainteraccion.getTxtNombre().setText(seleccionada.getNombre());
                vistainteraccion.getTxtTipo().setText(seleccionada.getTipo());
                vistainteraccion.getTxtHambre().setText(String.valueOf(seleccionada.getNivelHambre()));
                vistainteraccion.getTxtFelicidad().setText(String.valueOf(seleccionada.getNivelFelicidad()));
            }
        }
    }

    public void agregarDatos() {

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vistainteraccion.getBtnAlimentar()) {
            Mascota seleccionada = (Mascota) vistainteraccion.getListMascotas().getSelectedValue();
            if (seleccionada != null) {
                int nuevoNivelHambre = seleccionada.getNivelHambre() - 5;
                if (nuevoNivelHambre < 0) {
                    nuevoNivelHambre = 0;
                    JOptionPane.showMessageDialog(vistainteraccion, seleccionada.getNombre() + " esta Llen@");
                }
                seleccionada.setNivelHambre(nuevoNivelHambre);
                vistainteraccion.getTxtHambre().setText(String.valueOf(seleccionada.getNivelHambre()));
            } else {
                JOptionPane.showMessageDialog(vistainteraccion, "Seleccione una mascota primero");
            }

        } else if (e.getSource() == vistainteraccion.getBtnJugar()) {
            Mascota seleccionada = (Mascota) vistainteraccion.getListMascotas().getSelectedValue();
            if (seleccionada != null) {
                int nuevoNivelHambre = seleccionada.getNivelHambre() + 2;
                int nuevoNivelFelicidad = seleccionada.getNivelFelicidad() + 5;
                if (nuevoNivelHambre > 100) {
                    nuevoNivelHambre = 100;
                    JOptionPane.showMessageDialog(vistainteraccion, "Deberias alimentar a: " + seleccionada.getNombre());
                }
                if (nuevoNivelFelicidad > 100) {
                    nuevoNivelFelicidad = 100;
                    JOptionPane.showMessageDialog(vistainteraccion, seleccionada.getNombre() + " esta muy Feliz");
                }
                seleccionada.setNivelHambre(nuevoNivelHambre);
                seleccionada.setNivelFelicidad(nuevoNivelFelicidad);

                vistainteraccion.getTxtHambre().setText(String.valueOf(nuevoNivelHambre));
                vistainteraccion.getTxtFelicidad().setText(String.valueOf(nuevoNivelFelicidad));
            }
        } else if (e.getSource() == vistainteraccion.getBtnEliminar()) {
            int respuesta = JOptionPane.showConfirmDialog(vistainteraccion, "¿Esta segur@ que desea eliminar la mascota seleccionada? ");
            if (respuesta == JOptionPane.YES_OPTION) {
                eliminar();
            }
        }

    }

    public void eliminar() {
        Mascota seleccionada = (Mascota) vistainteraccion.getListMascotas().getSelectedValue();
        if (daomascota.eliminar(seleccionada)) {
            JOptionPane.showMessageDialog(vistainteraccion, "Mascota eliminada con exito");
            llenarListaMascotas();
        } else {
            JOptionPane.showMessageDialog(vistainteraccion, "Ha ocurrido un error al eliminar");
        }
    }

    public void finalizar() {
        vistainteraccion.dispose();
        this.daomascota = null;
        this.vistainteraccion = null;
    }
}
