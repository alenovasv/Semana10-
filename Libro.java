public class Libro extends RecursoBiblioteca implements Prestable {

    //Definimos atributos que son propios de la clase Libro

    int cantidad_paginas ;

    Libro ( String autor, String titulo, String categoria, int cantidad_paginas) {

        super(autor,titulo, categoria);
        this.cantidad_paginas = cantidad_paginas;

    }

    @Override
    public void prestar() {

        if (estaPrestado == false){

            System.out.println("Se ha prestado el libro: "+ this.titulo +" por favor, cuidelo");

            estaPrestado = true;

        } else {
            System.out.println("No se puede prestar el libro: "+ this.titulo +" dado que ya ha sido prestado con anterioridad");

        }


    }

    @Override
    public void devolver(){

        if (estaPrestado == true){

            System.out.println("Gracias por devolver el libro " + this.titulo);

            estaPrestado = false;


        }

        else {

            System.out.println("No podemos aceptar tu devolucion ya que nuestro Stock del libro " + this.titulo +" Ya esta lleno, posiblemente lo prestaste en otra libreria");
        }

    }

    @Override
    public boolean estaPrestado() {

        if (estaPrestado == true){

            System.out.println("El libro: "+ this.titulo +" esta prestado");
            return estaPrestado = true;

        } else {

            System.out.println("El libro: "+ this.titulo +" se encuentra disponible ");
            return estaPrestado = false;

        }
    }

    @Override
    public void mostrar_informacion() {
        System.out.println("El libro: "+ this.titulo + " existe en nuestra biblioteca su autor es: "+ this.autor + "pertenece a la categoria "+ this.categoria + " y consta de: "+ this.cantidad_paginas + "paginas");
    }
}
