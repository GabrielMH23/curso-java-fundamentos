import java.util.HashSet;

public class correosHashSet {
    public static void main(String[] args){
        HashSet<String> correosRegistrados = new HashSet<>();

        correosRegistrados.add("ana@mail.com");
        correosRegistrados.add("juan@mail.com");
        correosRegistrados.add("maria@mail.com");

        correosRegistrados.add("juan@mail.com");

        System.out.println("Tengo " + correosRegistrados.size() + " correos registrados.");

        System.out.println("¿Ya tengo el correo de maria@mail.com? " + correosRegistrados.contains("maria@mail.com"));
    }
}
