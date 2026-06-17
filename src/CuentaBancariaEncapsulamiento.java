class CuentaBancaria {
    private int saldo;

    public CuentaBancaria(int saldoInicial){
        saldo = saldoInicial;
    }

    public int getSaldo(){
        return saldo;
    }

    public void depositar(int cantidad){
        saldo = saldo + cantidad;
    }
}

public class CuentaBancariaEncapsulamiento {
    public static void main(String[] args){
        CuentaBancaria miCuenta = new CuentaBancaria(1000);

        miCuenta.depositar(500);

        int saldoActual = miCuenta.getSaldo();

        System.out.println("Mi saldo actual es de $" + saldoActual + " pesos.");
    }
}
