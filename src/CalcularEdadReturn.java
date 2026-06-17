public class CalcularEdadReturn {
    public static int calcularEdad(int anioNacimiento, int anioActual){
        int resultado = anioActual - anioNacimiento;
        return resultado;
    }

    public static void main(String[] args){
        int miEdadCalculada = calcularEdad(1991,2026);
        System.out.println("Mi edad actual es de "+ miEdadCalculada + " años.");
    }
}
