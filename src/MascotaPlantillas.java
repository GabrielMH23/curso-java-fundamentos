class Mascota {
    // Atributos
    String nombre;
    int edad;
    String especie;

    public void hacerSonido(){
        System.out.println("El " + especie + " " + nombre + " tiene " + edad + " años de edad.");
    }
}

public class MascotaPlantillas {
    public static void main(String[] args){
        Mascota miMascota = new Mascota();

        miMascota.nombre = "Chano";
        miMascota.edad = 5;
        miMascota.especie = "Loro";

        miMascota.hacerSonido();
    }
}
