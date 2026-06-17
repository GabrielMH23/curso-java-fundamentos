public class MultiplicarPrimerMetodo {
    public static void multiplicar(int a, int b){
        int resultado = a * b;
        System.out.println("El resultado de multiplicar " + a + " por " + b + " es igual a: " + resultado);
    }

    public static  void main(String[] args){
        multiplicar(5,4);
        multiplicar(7,3);
        multiplicar(11,11);
    }
}
