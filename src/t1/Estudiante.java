package t1;

public class Estudiante {
    private String nombre;
    private int edad;
    private String curso;

    public Estudiante(){
        this.nombre = "por asignar";
        this.edad = 0 ;
        this.curso = "por asignar";
    }
    public Estudiante(String nombre, String curso){
        this.nombre = nombre;
        this.curso = curso;
    }
    public Estudiante(String nombre, int edad, String curso){
        this(nombre, curso);
        this.edad = edad;
    }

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
    public String getCurso() {
        return curso;
    }
    public void setCurso(String curso) {
        this.curso = curso;
    }
   @Override
    public String toString() {
    return "Nombre: " + this.nombre +
           "\nEdad: " + this.edad +
           "\nCurso: " + this.curso;
}
}
