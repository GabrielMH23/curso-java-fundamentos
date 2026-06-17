interface Transporte {
    void arrancar();
    void detener();
}

class Bicicleta implements Transporte {
    @Override
    public void arrancar() {
        System.out.println("Pedaleando la bicicleta...");
    }

    @Override
    public void detener() {
        System.out.println("La bicicleta se detuvo.");
    }
}

class Automovil implements Transporte {
    @Override
    public void arrancar() {
        System.out.println("El automovil se esta moviendo.");
    }

    @Override
    public void detener() {
        System.out.println("El automovil se freno.");
    }
}

public class TransporteInterfaces {
    public static void main(String[] args) {
        Bicicleta miBici = new Bicicleta();
        miBici.arrancar();
        miBici.detener();
        Automovil miAuto = new Automovil();
        miAuto.arrancar();
        miAuto.detener();
    }
}
