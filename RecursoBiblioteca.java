//Clase abstracta base para todos los recursos de la biblioteca
//Centraliza los atributos y comportamientos comunos

public abstract class RecursoBiblioteca {


     //Definicion de atributos

    String autor;
    String titulo;
    String categoria;
    boolean estaPrestado;

    //Definicion del constructor

    RecursoBiblioteca(String autor, String titulo, String categoria) {

        this.autor =  autor;
        this.titulo = titulo;
        this.categoria = categoria;
        this.estaPrestado = false;
    }


}
