import java.util.HashMap;

public class Exercicio8 {
    public static void main(String[] args) {
        HashMap<String, String> capitais = new HashMap<>();

        capitais.put("Brasil", "Brasília");
        capitais.put("França", "Paris");
        capitais.put("Itália", "Roma");
        capitais.put("Espanha", "Madri");

        String pais = "Brasil";
        System.out.println("Capital de " + pais + ": " + capitais.get(pais));

        String capitalBusca = "Roma";
        for (String p : capitais.keySet()) {
            if (capitais.get(p).equals(capitalBusca)) {
                System.out.println("País da capital " + capitalBusca + ": " + p);
            }
        }
    }
}
