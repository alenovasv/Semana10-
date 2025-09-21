public class Revista extends RecursoBiblioteca implements Prestable {

    //Definimos atributos que son propios de la clase Revista

    int numero_publicacion ;

    Revista ( String autor, String titulo, String categoria, int numero_publicacion ) {

        super(autor,titulo, categoria);
        this.numero_publicacion = numero_publicacion;

    }

    @Override
    public void prestar() {

        if (estaPrestado == false){

            System.out.println("Se ha prestado la revista: "+ this.titulo +" por favor, cuidala");

            estaPrestado = true;

        } else {
            System.out.println("No se puede prestar la revista : "+ this.titulo +" dado que ya ha sido prestada con anterioridad");

        }


    }

    @Override
    public void devolver(){

        if (estaPrestado == true){

            System.out.println("Gracias por devolver la revista " + this.titulo);

            estaPrestado=false;

        }

        else {

            System.out.println("No podemos aceptar tu devolucion ya que nuestro Stock de la revista " + this.titulo +" Ya esta lleno, posiblemente lo prestaste en otra libreria");
        }

    }

    @Override
    public boolean estaPrestado() {
        if (estaPrestado == true){

            System.out.println("La revista: "+ this.titulo +" esta prestado");

            return estaPrestado = true;


        } else {

            System.out.println("La revista: "+ this.titulo +" se encuentra disponible ");

            return estaPrestado = false;


        }
    }

    @Override
    public void mostrar_informacion() {
        System.out.println("La revista: "+ this.titulo + "existe en nuestra biblioteca su autor es: "+ this.autor + "pertenece a la categoria "+ this.categoria + " y su numero de publicacion es "+ this.numero_publicacion) ;
    }
}