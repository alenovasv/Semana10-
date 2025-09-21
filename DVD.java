public class DVD extends RecursoBiblioteca implements Prestable {

    //Definimos atributos que son propios de la clase Revista

    int duracion_minutos;

    DVD ( String autor, String titulo, String categoria, int duracion_minutos ) {

        super(autor,titulo,categoria);
        this.duracion_minutos = duracion_minutos;

    }

    @Override
    public void prestar() {

        if (estaPrestado == false){

            System.out.println("Se ha prestado el DVD: "+ this.titulo +" por favor, cuidalo");

            estaPrestado = true;

        } else {
            System.out.println("No se puede prestar el DVD : "+ this.titulo +" dado que ya ha sido prestado con anterioridad");

        }


    }

    @Override
    public void devolver(){

        if (estaPrestado == true){

            System.out.println("Gracias por devolver el DVD " + this.titulo);
            estaPrestado = false;

        }

        else {

            System.out.println("No podemos aceptar tu devolucion ya que nuestro Stock del DVD " + this.titulo +" Ya esta lleno, posiblemente lo prestaste en otra libreria");
        }

    }

    @Override
    public boolean estaPrestado() {
        if (estaPrestado == true){

            System.out.println("El DVD: "+ this.titulo +" esta prestado");

            return estaPrestado = true;


        } else {

            System.out.println("El DVD: "+ this.titulo +" se encuentra disponible ");
            return estaPrestado = false;

        }
    }

    @Override
    public void mostrar_informacion() {
        System.out.println("El DVD: "+ this.titulo + " existe en nuestra biblioteca su autor es: "+ this.autor + "pertenece a la categoria "+ this.categoria + " y su duracion en minutos es: "+ this.duracion_minutos) ;
    }
}