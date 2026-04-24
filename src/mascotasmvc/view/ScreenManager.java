/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mascotasmvc.view;

import mascotasmvc.controler.CInteraccion;
import mascotasmvc.controler.CMascota;
import mascotasmvc.controler.CMenu;
import mascotasmvc.controler.CVisualizacionMascotas;
import mascotasmvc.model.MascotaDAO;

/**
 *
 * @author Acer
 */
public class ScreenManager {

    public static void abrirMenu() {
        VMenu vistamenu = new VMenu();
        CMenu menucontroler = new CMenu(vistamenu);

        vistamenu.setVisible(true);
        vistamenu.setLocationRelativeTo(null);
        vistamenu.setTitle("Tamagotchi");
    }

    public static void cerrarMenu(CMenu menucontroler) {
        if (menucontroler != null) {
            menucontroler.finalizar();
            menucontroler = null;
        }
    }

    public static void abrirNuevaMascota() {
        VNuevaMascota vistanuevamascota = new VNuevaMascota();
        MascotaDAO daoNuevaMascota = new MascotaDAO();

        CMascota mascotaControler = new CMascota(daoNuevaMascota, vistanuevamascota);

        vistanuevamascota.setVisible(true);
        vistanuevamascota.setLocationRelativeTo(null);
        vistanuevamascota.setTitle("Crear");
    }

    public static void cerrarNuevaMascota(CMascota mascotaControler) {
        if (mascotaControler != null) {
            mascotaControler.finalizar();
            mascotaControler = null;
            abrirMenu();
        }
    }

    public static void abrirInteractuar() {
        VInteractuar vistainteraccion = new VInteractuar();
        MascotaDAO daoNuevaMascota = new MascotaDAO();

        CInteraccion interaccionControler = new CInteraccion(vistainteraccion, daoNuevaMascota);
        interaccionControler.llenarListaMascotas();
        vistainteraccion.setVisible(true);
        vistainteraccion.setLocationRelativeTo(null);
        vistainteraccion.setTitle("Interactuar");
    }

    public static void cerrarInteractuar(CInteraccion interaccionControler) {
        if (interaccionControler != null) {
            interaccionControler.finalizar();
            interaccionControler = null;
            abrirMenu();
        }

    }

    public static void abrirVerMascotas() {
        VMascotas vistaVerMascotas = new VMascotas();
        MascotaDAO daoNuevaMascota = new MascotaDAO();

        CVisualizacionMascotas controlerVerMascotas = new CVisualizacionMascotas(vistaVerMascotas, daoNuevaMascota);
       controlerVerMascotas.tablaVerMascotas();
        vistaVerMascotas.setVisible(true);
        vistaVerMascotas.setLocationRelativeTo(null);
        vistaVerMascotas.setTitle("Mascotas Registradas");
    }

    public static void cerrarVerMascotas(CVisualizacionMascotas controlerVerMascotas) {
        if (controlerVerMascotas != null) {
            controlerVerMascotas.finalizar();
            controlerVerMascotas = null;
            abrirMenu();
        }
    }
}
