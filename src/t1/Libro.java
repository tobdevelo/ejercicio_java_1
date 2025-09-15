package t1;
//definicion de la clase Libro y sus atributos
public class Libro{
    private String titulo;
    private String autor;
    private int numero_de_paginas;
    //metodo constructor
    public Libro(){
        this.titulo="por asignar";
        this.autor="por asignar";
        this.numero_de_paginas=0;
    }
    //metodo constructor con parametros
    public Libro(String titulo, String autor, int numero_de_paginas){
        this.titulo = titulo;
        this.autor = autor;
        this.numero_de_paginas = numero_de_paginas;
    }
    //metodos get y set de cada atributo
     public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    public String getAutor() {
        return autor;
    }   
    public void setAutor(String autor) {
        this.autor = autor;
    }   
    public int getNumero_de_paginas() {
        return numero_de_paginas;
    }   
    public void setNumero_de_paginas(int numero_de_paginas) {
        this.numero_de_paginas = numero_de_paginas;
    }
    @Override
    public String toString() {
    return "Titulo: " + this.titulo +
           "\nAutor: " + this.autor +
           "\nNumero de paginas: " + this.numero_de_paginas;
}
}
