package clases;

public class Persona {
    //Atributos de la clase Persona
    private String nombre;
    private int edad;

    //Constructor lo que recibe el metodo  y lo guardamos en el atributos
    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public void despliegaInformacion() {
        System.out.println("Informacion de la persona:");
        System.out.println("Nombre: " + nombre);
        System.out.println("Edad: " + edad + " años");
    }
}