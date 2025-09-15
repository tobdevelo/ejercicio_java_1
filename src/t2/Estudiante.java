package t2;

public class Estudiante {
    String nombre;
    int edad;

        public Estudiante(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    public Estudiante() {
        this("Jorge", 43);
    }
    public void mostrarEstudiante(){  {
        System.out.println("Estudiante: " + this.nombre );
        System.out.println("Edad: " + this.edad );
    }
    
    }
        
    }
