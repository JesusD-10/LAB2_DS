class JugadorPro extends ClubProfesional {

    // 🔹 Atributos propios (3 nuevos → total 12 con herencia)
    String nombreJugador;
    int edad;
    String posicion;

    // 🔹 Constructor
    public JugadorPro(String nombre, int jugadores, String tipo,
                      int duracion, String balon, String reglas,
                      String nombreClub, String ciudad, int fundacion,
                      String nombreJugador, int edad, String posicion) {

        super(nombre, jugadores, tipo, duracion, balon, reglas,
                nombreClub, ciudad, fundacion);

        this.nombreJugador = nombreJugador;
        this.edad = edad;
        this.posicion = posicion;
    }

    // 🔹 Método para mostrar TODOS los atributos (los 12)
    public void mostrar() {
        System.out.println("=== DATOS DEL JUGADOR ===");

        // Nivel 1 (Deporte)
        System.out.println("Deporte: " + nombre);
        System.out.println("Jugadores: " + jugadores);
        System.out.println("Tipo: " + tipo);

        // Nivel 2 (FutbolProfesional)
        System.out.println("Duración: " + duracion);
        System.out.println("Balón: " + balon);
        System.out.println("Reglas: " + reglas);

        // Nivel 3 (ClubProfesional)
        System.out.println("Club: " + nombreClub);
        System.out.println("Ciudad: " + ciudad);
        System.out.println("Fundación: " + fundacion);

        // Nivel 4 (JugadorPro)
        System.out.println("Nombre: " + nombreJugador);
        System.out.println("Edad: " + edad);
        System.out.println("Posición: " + posicion);

        System.out.println("-------------------------");
    }
}