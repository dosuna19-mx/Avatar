package Personaje;

import Interfaces.IMaestroViento;
import Interfaces.ISabio;

public class Toph extends MaestroUnElemento implements ISabio, IMaestroViento {

    public Toph(String nombre, String nacion, String estadoAnimo) {
        super(nombre, nacion, estadoAnimo);
    }

    @Override
    public void controlarViento() {
        System.out.println("Yo: Toph. Estoy controlando el viento.");
    }

    @Override
    public void atacar() {
        System.out.println("Yo: Toph. Te atacare con el viento.");
    }

    @Override
    public void darConsejoFilosofico() {
        System.out.println("No siempre se gana, pero se aprende.");
    }
}
