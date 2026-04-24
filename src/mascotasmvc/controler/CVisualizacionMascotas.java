/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mascotasmvc.controler;

import javax.swing.table.DefaultTableModel;
import mascotasmvc.model.Mascota;
import mascotasmvc.model.MascotaDAO;
import mascotasmvc.view.VMascotas;

/**
 *
 * @author Acer
 */
public class CVisualizacionMascotas {
private  VMascotas vistamascotas;
private  MascotaDAO daomascota;

    public CVisualizacionMascotas(VMascotas vistamascotas, MascotaDAO daomascota) {
        this.vistamascotas = vistamascotas;
        this.daomascota = daomascota;
        
    }
    public void tablaVerMascotas(){
        DefaultTableModel tblmodelovermascotas = (DefaultTableModel) vistamascotas.getTblVerMascotas().getModel();
        tblmodelovermascotas.setRowCount(0);
        Object[] fila =new Object[4];
        for (Mascota t : daomascota.consultarMascotas()) {
            fila[0] = t.getNombre();
            fila[1] = t.getTipo();
            fila[2] = t.getNivelHambre();
            fila[3] = t.getNivelFelicidad();
            tblmodelovermascotas.addRow(fila);
            
        }
    }
public void finalizar(){
    vistamascotas.dispose();
    this.daomascota=null;
    this.vistamascotas=null;
}
}
