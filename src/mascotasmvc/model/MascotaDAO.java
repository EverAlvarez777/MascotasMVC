/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mascotasmvc.model;

import java.util.ArrayList;
import java.util.List;
import mascotasmvc.model.Mascota;

/**
 *
 * @author Acer
 */
public class MascotaDAO {

    private static List<Mascota> mascotas = new ArrayList();

    public boolean nuevaMascota(Mascota mascota) {
        for (Mascota w : mascotas) {
         if(w.getNombre().equals(mascota.getNombre())&&w.getTipo().equals(mascota.getTipo())){
         return false;    
         }   
        }
            return mascotas.add(mascota);
        }
    
   public List<Mascota> consultarMascotas (){
    return mascotas;
   }
   public boolean eliminar(Mascota mascota){
       for (Mascota d : mascotas) {
       if(d.getNombre().equals(mascota.getNombre())){
         return mascotas.remove(d);
       }   
       }
        return false;
   
   }
}

