//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Vehiculo camion = new Camion("Scania", "Negro", 4000);
    Vehiculo moto = new Moto("Yamaha", "Verde", 500);

IO.println(camion.generarInformacion(100, "amarillo", "Fton"));


}


