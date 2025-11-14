package com.listaOrdenada;

public class Main {
    public static void main(String[] args) {
        System.out.println("Demostración de Lista Simplemente Ordenada (ascendente)");
        ListaOrdenada<Integer> lista = new ListaOrdenada<>();

        System.out.println("\nInsertando valores: 5, 3, 9, 1, 4, 5 (incluye duplicado)");
        int[] valores = {5, 3, 9, 1, 4, 5};
        for (int v : valores) {
            System.out.println("  Insertando: " + v);
            lista.insert(v);
            System.out.println("    Estado actual: " + lista);
        }

        System.out.println("\nEstado final después de inserciones: " + lista);
        lista.printDetailed();

        System.out.println("\nOperaciones de búsqueda: buscar 4 y 7");
        System.out.println("  Contiene 4? " + lista.contains(4));
        System.out.println("  Contiene 7? " + lista.contains(7));

        System.out.println("\nEliminando elementos: 3, 5, 10 (no existente)");
        int[] eliminar = {3, 5, 10};
        for (int v : eliminar) {
            System.out.println("  Eliminando: " + v);
            boolean removed = lista.remove(v);
            System.out.println("    Resultado de eliminación: " + removed);
            System.out.println("    Estado actual: " + lista);
        }

        System.out.println("\nTamaño de la lista: " + lista.size());
        System.out.println("¿Lista vacía? " + lista.isEmpty());

        System.out.println("\nLimpiando la lista...");
        lista.clear();
        System.out.println("  Estado después de clear: " + lista);
        System.out.println("  ¿Lista vacía? " + lista.isEmpty());

        System.out.println("\nDemostración completada.");
    }
}