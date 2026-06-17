abstract class Electrodomestico {
    String marca;

    public void mostrarMarca(){
        System.out.println("Este aparato es de la marca " + marca);
    }

    public abstract void encender();
}

class Television extends Electrodomestico {
    @Override
    public void encender(){
        System.out.println("La televisión está encendiendo la pantalla...");
    }
}

public class ElectrodomesticoClasesAbstractas {
    public static void main(String[] args){
        Television miAparato = new Television();

        miAparato.marca = "Patito";
        miAparato.mostrarMarca();
        miAparato.encender();
    }
}
