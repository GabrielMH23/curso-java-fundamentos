class Animal {
    String nombre;

    public void comer(){
        System.out.println("El animalito " + nombre + " esta comiendo");
    }
}

class Gato extends Animal {
    public void maullar(){
        System.out.println("¡Y dice miau miau!");
    }
}

public class AnimalHerencias {
    public static void main(String[] args){
        Gato miGato = new Gato();

        miGato.nombre = "Peluches";

        miGato.comer();
        miGato.maullar();
    }
}
