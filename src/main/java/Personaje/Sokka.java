package Personaje;

import Interfaces.IEstratega;
import Interfaces.INoMaestros;

public class Sokka extends Personaje implements IEstratega, INoMaestros {
    private boolean tengoBoomerang;

    public Sokka() {
        super("Sokka","Agua");
        tengoBoomerang=true;
    }

    public void setTengoBoomerang(boolean tengoBoomerang) {
        this.tengoBoomerang = tengoBoomerang;
    }

    public boolean getTengoBoomerang() {
        return tengoBoomerang;
    }

    public String toString(){
        return nombre+" : "+nacion;
    }

    @Override
    public void planearBatalla() {
        System.out.println("Planeando mi estrategia para la batalla!");
    }

    @Override
    public void noControlaElementos() {
        System.out.println("No controlo algun elemento.");
    }
}
