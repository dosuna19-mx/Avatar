package Personaje;

import Interfaces.IMaestroAgua;

public class Katara extends MaestroUnElemento implements IMaestroAgua {

    public Katara(){
        super("Katara","Agua", "Feliz");
    }

    @Override
    public void controlarAgua() {
        System.out.println("Yo: Katara, ataco con elemento Agua)");

    }

    @Override
    public void atacar() {
        System.out.println("Katara Comienza a atacar");
    }
}
