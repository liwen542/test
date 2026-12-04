package cl.duoc.prueba.model;

public class Perro {
    private int codigo;
    private String nombre;
    private String raza;

    public Perro() {
    }

    public Perro(int codigo, String nombre, String raza) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.raza = raza;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getRaza() {
        return raza;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setRaza(String raza) {
        this.raza = raza;
    }

    @Override
    public String toString() {
        return "Perro{" +
                "codigo=" + codigo +
                ", nombre='" + nombre + '\'' +
                ", raza='" + raza + '\'' +
                '}';
    }


    //test de git usando code with me

}
