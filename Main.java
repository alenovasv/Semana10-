//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //Creacion de las instancias

        Libro libro1 = new Libro("yuval harari", "Homo Sapiens", "historia" , 496);
        Libro libro2 = new Libro("J.K.Rowling", "Harry Potter y la piedra filosofal", "fantasia", 256) ;

        Revista revista1 = new Revista("Natgeo", "Los secretos del oceano" , "ciencia", 48005) ;
        Revista revista2 = new Revista("Zinet Media Global", "Muy Interesante Descifrando el Universo", "ciencia", 2546) ;

        DVD dvd1 = new DVD("Universal Pictures", "Rapidos y Furiosos 1", "Accion", 106) ;
        DVD dvd2 = new DVD ("Warner Bros", "Batman Begins", "Superheroes", 140) ;

        libro1.prestar();
        libro2.prestar();

        libro1.devolver();
        libro1.estaPrestado();
        libro1.mostrar_informacion();


        revista1.prestar();
        revista1.estaPrestado();
        revista1.devolver();
        revista1.mostrar_informacion();

        dvd2.prestar();
        dvd2.estaPrestado();
        dvd2.devolver();
        dvd2.mostrar_informacion();



    }
}