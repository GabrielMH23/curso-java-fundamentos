import java.util.HashMap;

public class AgendaHashMap {
    public static void main(String[] args) {
        HashMap<String, String> agenda = new HashMap<>();

        agenda.put("Diana", "5512345678");
        agenda.put("Alejandra", "5511223344");
        agenda.put("Mamá", "5512341234");
        agenda.put("Papá", "5511122233");

        System.out.println("El número de Diana es " + agenda.get("Diana"));

        agenda.remove("Mamá");

        System.out.println("Ahora tengo " + agenda.size() + " registros en mi agenda");
    }
}
