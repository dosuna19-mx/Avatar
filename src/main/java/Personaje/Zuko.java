package Personaje;
import Interfaces.IMaestroFuego;

public class Zuko extends MaestroUnElemento implements IMaestroFuego {

    public Zuko(){
        super("Zuko","Fuego","Decepcionado");
    }

    @Override
    public void controlarFuego() {
        System.out.println("Yo: Zuko. Te atacare con fuego");
    }

    @Override
    public void atacar() {
        System.out.println("Yo: Zuko. Te ataco con fuego.");
    }
}
