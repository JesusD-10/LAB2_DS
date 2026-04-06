class ArbitroPro extends LigaProfesional {
    String nombreArbitro;
    int edad;
    String categoria;

    public ArbitroPro(String nombre, int jugadores, String tipo,
                      int duracion, String balon, String reglas,
                      String nombreLiga, int equipos, String pais,
                      String nombreArbitro, int edad, String categoria) {

        super(nombre, jugadores, tipo, duracion, balon, reglas,
                nombreLiga, equipos, pais);

        this.nombreArbitro = nombreArbitro;
        this.edad = edad;
        this.categoria = categoria;
    }

    public void mostrar() {
        System.out.println("Arbitro: " + nombreArbitro + " - " + categoria);
    }
}