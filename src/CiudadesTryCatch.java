public class CiudadesTryCatch {
    public static void main(String[] args){
        String[] ciudades = {"México","Corea"};

        try{
            System.out.println(ciudades[5]);
        }
        catch(Exception e){
            System.out.println("Error: Intentaste buscar una ciudad que no existe en la lista.");
        }
    }
}
