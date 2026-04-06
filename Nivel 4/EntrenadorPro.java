class EntrenadorPro extends ClubProfesional {
    String nombreEntrenador;
    int edad;
    String experiencia;

    public EntrenadorPro(String nombre, int jugadores, String tipo,
                         int duracion, String balon, String reglas,
                         String nombreClub, String ciudad, int fundacion,
                         String nombreEntrenador, int edad, String experiencia) {

        super(nombre, jugadores, tipo, duracion, balon, reglas,
                nombreClub, ciudad, fundacion);

        this.nombreEntrenador = nombreEntrenador;
        this.edad = edad;
        this.experiencia = experiencia;
    }

    public void mostrar() {
        System.out.println("Entrenador: " + nombreEntrenador + " - " + experiencia);
    }
}