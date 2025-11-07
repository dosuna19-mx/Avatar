package Personaje;

import Interfaces.*;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        /*
        Sokka sokka=new Sokka();
        sokka.presentacion();
        System.out.println("-----------");
        Personaje personaje=new Personaje();
        personaje.presentacion();

        Katara katara = new Katara();
        katara.presentacion();
        katara.atacar();
        System.out.println("----------");
        Aang aang = new Aang();
        aang.presentacion();
        aang.setEstadoAvatar(true);
        aang.controlarAgua();
        */

        System.out.println("----------");
        List<Personaje> equipoAvatar =  new ArrayList<Personaje>();
        Aang aang = new Aang();
        Katara katara = new Katara();
        Sokka sokka=new Sokka();
        Zuko zuko = new Zuko();
        Iroh iroh = new Iroh();
        Toph toph = new Toph("Toph","Viento","Enojado");
        equipoAvatar.add(sokka);
        equipoAvatar.add(katara);
        equipoAvatar.add(iroh);
        equipoAvatar.add(toph);
        equipoAvatar.add(zuko);
        equipoAvatar.add(aang);

        for (Personaje p : equipoAvatar) {
            p.presentacion();
            if (p instanceof ISabio) {
                ((ISabio) p).darConsejoFilosofico();
            }
            if (p instanceof IMaestroViento){
                ((IMaestroViento) p).controlarViento();
            }
            if (p instanceof IMaestroFuego){
                ((IMaestroFuego) p).controlarFuego();
            }
            if (p instanceof IMaestroTierra){
                ((IMaestroTierra) p).controlarTierra();
            }
            if (p instanceof IMaestroAgua){
                ((IMaestroAgua) p).controlarAgua();
            }
            if (p instanceof IEstratega){
                ((IEstratega) p).planearBatalla();
            }
            if (p instanceof INoMaestros){
                ((INoMaestros) p).noControlaElementos();
            }
            System.out.println("----------");
        }
    }
}