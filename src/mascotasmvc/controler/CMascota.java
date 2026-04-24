/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mascotasmvc.controler;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import mascotasmvc.model.Mascota;
import mascotasmvc.model.MascotaDAO;
import mascotasmvc.view.VNuevaMascota;

/**
 *
 * @author Acer
 */
public class CMascota implements ActionListener {

    MascotaDAO daomascota;
    VNuevaMascota vistanuevamascota;
    public CMascota(MascotaDAO daomascota, VNuevaMascota vistanuevamascota) {
        this.daomascota = daomascota;
        this.vistanuevamascota = vistanuevamascota;
   
        this.vistanuevamascota.getBtnGato().addActionListener(this);
        this.vistanuevamascota.getBtnPerro().addActionListener(this);
        this.vistanuevamascota.getBtnPez().addActionListener(this);
        this.vistanuevamascota.getBtnGuardar().addActionListener(this);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == vistanuevamascota.getBtnGuardar()) {
            guardarMascota();
        }else if(e.getSource()==vistanuevamascota.getBtnPerro()){
         vistanuevamascota.getTxtTipo().setText("Perro");   
        }else if(e.getSource()==vistanuevamascota.getBtnGato()){
         vistanuevamascota.getTxtTipo().setText("Gato");   
        }else if(e.getSource()==vistanuevamascota.getBtnPez()){
         vistanuevamascota.getTxtTipo().setText("Pez");   
        }
    }

    public void guardarMascota() {
        try {
            Mascota mascota = recogerDatos();
            if (daomascota.nuevaMascota(mascota)) {
                JOptionPane.showMessageDialog(vistanuevamascota, "¡Mascota creada con Exito!\n    Cuidala bien");
            }else{
             JOptionPane.showMessageDialog(vistanuevamascota, "La mascota ya fue creada");   
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(vistanuevamascota, "Error al guardar: " + e.getMessage());
        }
    }

    public Mascota recogerDatos() {
        String nombre = vistanuevamascota.getTxtNombre().getText();
        String tipo = tipoMascota();
        int nivelHambre = 100;
        int nivelFelicidad = 0;
        Mascota nm = new Mascota(nombre, tipo, nivelHambre, nivelFelicidad);
        return nm;
    }

    public String tipoMascota() {
        
        return vistanuevamascota.getTxtTipo().getText();
    }
    public void finalizar(){
        vistanuevamascota.dispose();
        this.vistanuevamascota=null;
        this.daomascota=null; 
    }
   
}
