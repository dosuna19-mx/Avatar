package Personaje;

import Interfaces.IMaestroAgua;
import Interfaces.IMaestroFuego;
import Interfaces.IMaestroTierra;
import Interfaces.IMaestroViento;

public class Aang extends Personaje implements IMaestroViento, IMaestroTierra, IMaestroAgua, IMaestroFuego {

    private boolean estadoAvatar;
    public Aang(){
        super("Aang", "Aire del este", "Feliz");
    }

    @Override
    public void controlarAgua() {
        if (estadoAvatar){
            System.out.println("Agua control, con todo el poder de mis vidas pasadas");
        }
        System.out.println("Ataque control agua");
    }

    @Override
    public void controlarFuego() {
        if (estadoAvatar){
            System.out.println("Fuego control, con todo el poder de mis vidas pasadas");
        }
        System.out.println("Ataque control Fuego");
    }

    @Override
    public void controlarTierra() {
        if (estadoAvatar){
            System.out.println("Tierra control, con todo el poder de mis vidas pasadas");
        }
        System.out.println("Ataque control Tierra");
    }

    @Override
    public void controlarViento() {
        if (estadoAvatar){
            System.out.println("Viento control, con todo el poder de mis vidas pasadas");
        }
        System.out.println("Ataque control Viento");
    }


    public void setEstadoAvatar(boolean estado){
        this.estadoAvatar = estado;
    }

    public boolean getEstadoAvatar(){
        return estadoAvatar;
    }
}
