public class Moto extends Vehiculo{


    private String color= "Verde";
    private String marca = "Yamaha";


    public Moto (String marca, String color, Integer cilindraje){
        super(cilindraje, color, marca);
    }

    @Override
    protected boolean cilindraje() {
        return (cilindraje >= 100 && cilindraje <= 1200);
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
    protected String generarInformacion(Integer cilindraje, String color, String marca) {
        return "Vehiculo de cilindraje: " + cilindraje + "," + "De color: " + color + "," + "De marca: " + marca ;
    }


}
