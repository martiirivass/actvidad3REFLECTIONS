package Reflections.TP2;

import java.util.ArrayList;
import java.util.List;

public class main {
    public static void main(String[] args) {
        //  Caja con String
        Caja<String> cajaTexto = new Caja<>("Hola Generics");
        System.out.println(cajaTexto);

        // Caja con Integer
        Caja<Integer> cajaNumero = new Caja<>(123);
        System.out.println(cajaNumero);

        //  Uso de colecciones con generics
        List<String> listaStrings = new ArrayList<>();
        listaStrings.add("Uno");
        listaStrings.add("Dos");
        // listaStrings.add(123);  // Error solo acepta String
        System.out.println("Lista con generics: " + listaStrings);

        //Uso de colecciones sin generics
        List listaSinTipo = new ArrayList();
        listaSinTipo.add("Texto");
        listaSinTipo.add(456); // ✅ Se puede, pero es riesgoso
        System.out.println("Lista sin generics: " + listaSinTipo);

        // Riesgo: al extraer elementos tenemos que hacer cast
        String texto = (String) listaSinTipo.get(0); // ok
        // String error = (String) listaSinTipo.get(1); // ⚠️ ClassCastException en runtime
    }
}
