package Personaje;

import Interfaces.IMaestroFuego;
import Interfaces.ISabio;

public class Iroh extends MaestroUnElemento implements IMaestroFuego, ISabio {

    public Iroh() {
        super("Iroh", "Fuego", "Decidido");
    }

    @Override
    public void controlarFuego() {
        System.out.println("Yo: Iroh, te ataco con el fuego");
    }

    @Override
    public void darConsejoFilosofico() {
        System.out.println("No caigas si todo se ve que esta perdido.");
    }

    @Override
    public void atacar() {
        System.out.println("Yo: Iroh, comiienzo a atacarte");
    }
}
