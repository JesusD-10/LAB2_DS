class ClubProfesional extends FutbolProfesional {
    String nombreClub;
    String ciudad;
    int fundacion;

    public ClubProfesional(String nombre, int jugadores, String tipo,
                           int duracion, String balon, String reglas,
                           String nombreClub, String ciudad, int fundacion) {

        super(nombre, jugadores, tipo, duracion, balon, reglas);
        this.nombreClub = nombreClub;
        this.ciudad = ciudad;
        this.fundacion = fundacion;
    }
}