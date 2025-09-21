// Nuestra interfaz define el "contrato" que deben cumplir
// todos los recursos que puedan ser prestados en la biblioteca.
// Por ejemplo: un libro, una revista o incluso un DVD.
public interface Prestable {

    // Método para prestar el recurso
    // La idea es que cuando se use, se cambie el estado a "prestado".
    void prestar();

    // Método para devolver el recurso a la biblioteca.
    // Esto básicamente es lo contrario de prestar.
    void devolver();

    // Método que nos dice si el recurso ya está prestado o no.
    // Devuelve true si está prestado, false si está disponible.
    boolean estaPrestado();

    void mostrar_informacion();
}
