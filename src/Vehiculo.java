public abstract class Vehiculo {

 protected Integer cilindraje;
 protected String color;
 protected String marca;

public Vehiculo (Integer cilindraje, String color, String marca){
    this.cilindraje = cilindraje;
    this.color = color;
    this.marca = marca;
}

protected abstract boolean cilindraje ();
protected abstract String color ();
protected abstract String marca ();
protected abstract String generarInformacion (Integer cilindraje, String color, String marca);


}
