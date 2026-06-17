import java.util.ArrayList;

public class InventarioArrayList {
    public static void main(String[] args){
        ArrayList<String> inventario = new ArrayList<>();

        inventario.add("Espada");
        inventario.add("Poción");
        inventario.add("Mapa");

        System.out.println("Tengo " + inventario.size() + " objetos en mi inventario.");

        inventario.remove("Poción");

        System.out.println("Use mi poción, ahora solo me quedan " + inventario.size() + " objetos en mi inventario." );

        for (int i = 0; i <= inventario.size() - 1; i++){
            System.out.println("El objeto " + (i+1) + " es un/una " + inventario.get(i));
        }
    }
}
