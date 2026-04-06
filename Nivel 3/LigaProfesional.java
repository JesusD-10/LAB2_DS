class LigaProfesional extends FutbolProfesional {
    String nombreLiga;
    int equipos;
    String pais;

    public LigaProfesional(String nombre, int jugadores, String tipo,
                           int duracion, String balon, String reglas,
                           String nombreLiga, int equipos, String pais) {

        super(nombre, jugadores, tipo, duracion, balon, reglas);
        this.nombreLiga = nombreLiga;
        this.equipos = equipos;
        this.pais = pais;
    }
}