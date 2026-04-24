/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mascotasmvc.controler;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import mascotasmvc.view.ScreenManager;
import mascotasmvc.view.VMenu;

/**
 *
 * @author Acer
 */
public class CMenu implements ActionListener{
private VMenu vistamenu;

    public CMenu(VMenu vistamenu) {
        this.vistamenu = vistamenu;
        
        this.vistamenu.getBtnCrearMascota().addActionListener(this);
        this.vistamenu.getBtnInteractuar().addActionListener(this);
        this.vistamenu.getBtnVerMascotas().addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==vistamenu.getBtnCrearMascota()){
            ScreenManager.abrirNuevaMascota();
        }else if(e.getSource()== vistamenu.getBtnInteractuar()){
            ScreenManager.abrirInteractuar();           
        }else if(e.getSource()==vistamenu.getBtnVerMascotas()){
            ScreenManager.abrirVerMascotas();
        }
    }
  public void finalizar(){
   vistamenu.dispose();
   this.vistamenu = null;
  }

}
