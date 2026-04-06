class JugadorAmateur extends ClubAmateur {
    String nombreJugador;
    int edad;
    String posicion;

    public JugadorAmateur(String nombre, int jugadores, String tipo,
                          int duracion, String superficie, String arbitraje,
                          String nombreClub, String barrio, int antiguedad,
                          String nombreJugador, int edad, String posicion) {

        super(nombre, jugadores, tipo, duracion, superficie, arbitraje,
                nombreClub, barrio, antiguedad);

        this.nombreJugador = nombreJugador;
        this.edad = edad;
        this.posicion = posicion;
    }

    public void mostrar() {
        System.out.println("=== DATOS DEL JUGADOR AMATEUR ===");

        // Nivel 1
        System.out.println("Deporte: " + nombre);
        System.out.println("Jugadores: " + jugadores);
        System.out.println("Tipo: " + tipo);

        // Nivel 2
        System.out.println("Duración: " + duracion);
        System.out.println("Superficie: " + superficie);
        System.out.println("Arbitraje: " + arbitraje);

        // Nivel 3
        System.out.println("Club: " + nombreClub);
        System.out.println("Barrio: " + barrio);
        System.out.println("Antigüedad: " + antiguedad);

        // Nivel 4
        System.out.println("Nombre: " + nombreJugador);
        System.out.println("Edad: " + edad);
        System.out.println("Posición: " + posicion);

        System.out.println("-------------------------");
    }
}