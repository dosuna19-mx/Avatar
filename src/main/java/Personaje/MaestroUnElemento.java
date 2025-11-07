package Personaje;

public abstract class MaestroUnElemento extends Personaje {

    public MaestroUnElemento(String nombre, String nacion, String estadoAnimo){
        super(nombre, nacion, estadoAnimo);
    }
    public abstract void atacar();
}
