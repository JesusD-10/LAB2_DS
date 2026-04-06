class FutbolProfesional extends Deporte {
    int duracion;
    String balon;
    String reglas;

    public FutbolProfesional(String nombre, int jugadores, String tipo,
                             int duracion, String balon, String reglas) {
        super(nombre, jugadores, tipo);
        this.duracion = duracion;
        this.balon = balon;
        this.reglas = reglas;
    }
}