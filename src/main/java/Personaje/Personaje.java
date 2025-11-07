package Personaje;

public class Personaje {
    protected String nombre;
    protected String nacion;
    protected String estadoAnimo;

    public Personaje(){
        nombre="desconocido";
        this.nacion="tierra";
        this.estadoAnimo="Enojado";
    }

    public Personaje(String nombre, String nacion) {
        this.nombre=nombre;
        this.nacion=nacion;
        this.estadoAnimo="Feliz";
    }

    public Personaje(String nombre, String nacion, String estadoAnimo) {
        this.nombre=nombre;
        this.nacion=nacion;
        this.estadoAnimo=estadoAnimo;
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
    }

    public String getNacion() {
        return nacion;
    }
    public void setNacion(String nacion) {}

    public String toString(){
        return nombre + " : " + nacion;
    }

    public void presentacion(){
        System.out.println("Hola, soy "+nombre+". Soy de la nacion de "+nacion
        +". Estoy "+estadoAnimo);
    }
}
