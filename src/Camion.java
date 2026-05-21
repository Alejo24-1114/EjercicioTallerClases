public class Camion extends Vehiculo {

    private String color= "Negro";
    private String marca = "Scania";



    public Camion (String marca, String color, Integer cilindraje){
        super(cilindraje, color, marca);
    }

    @Override
    protected boolean cilindraje() {

        return (cilindraje >= 2900 && cilindraje <= 12882);
    }

    @Override
    protected String color() {
        return color;
    }

    @Override
    protected String marca() {
        return marca;
    }

    @Override
    protected String generarInformacion(Integer cilindraje , String color, String marca) {

        return "Vehiculo de cilindraje: " + cilindraje + "," + "De color: " + color + "," + "De marca: " + marca ;
    }

}
