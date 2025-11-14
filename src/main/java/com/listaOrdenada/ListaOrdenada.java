package com.listaOrdenada;

/**
 * Lista simplemente enlazada ordenada (ascendente) genérica.
 * Los elementos deben implementar Comparable<T> para permitir el orden.
 *
 * Insert mantiene la lista ordenada en orden ascendente.
 * Duplicados se permiten y se colocan después de los elementos iguales existentes.
 */
public class ListaOrdenada<T extends Comparable<T>> {

    // Nodo interno privado
    private static class Node<T> {
        T data;
        Node<T> next;

        Node(T data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node<T> head;
    private int size;

    public ListaOrdenada() {
        this.head = null;
        this.size = 0;
    }

    /**
     * Inserta un valor manteniendo el orden ascendente.
     * Si la lista está vacía o el valor es menor que la cabeza, se inserta al inicio.
     */
    public void insert(T value) {
        Node<T> newNode = new Node<>(value);
        if (head == null || head.data.compareTo(value) > 0) {
            // Insertar al principio
            newNode.next = head;
            head = newNode;
        } else {
            // Buscar la posición correcta: avanzamos mientras el siguiente sea <= value
            Node<T> curr = head;
            while (curr.next != null && curr.next.data.compareTo(value) <= 0) {
                curr = curr.next;
            }
            newNode.next = curr.next;
            curr.next = newNode;
        }
        size++;
    }

    /**
     * Elimina la primera ocurrencia del valor especificado.
     * @return true si se eliminó, false si no se encontró.
     */
    public boolean remove(T value) {
        if (head == null) return false;
        if (head.data.compareTo(value) == 0) {
            head = head.next;
            size--;
            return true;
        }
        Node<T> curr = head;
        while (curr.next != null && curr.next.data.compareTo(value) != 0) {
            curr = curr.next;
        }
        if (curr.next == null) return false; // no encontrado
        // eliminar curr.next
        curr.next = curr.next.next;
        size--;
        return true;
    }

    /**
     * Comprueba si la lista contiene el valor.
     */
    public boolean contains(T value) {
        Node<T> curr = head;
        while (curr != null) {
            if (curr.data.compareTo(value) == 0) return true;
            curr = curr.next;
        }
        return false;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void clear() {
        head = null;
        size = 0;
    }

    /**
     * Representación en una sola línea: [a -> b -> c]
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        Node<T> curr = head;
        while (curr != null) {
            sb.append(curr.data);
            if (curr.next != null) sb.append(" -> ");
            curr = curr.next;
        }
        sb.append("]");
        return sb.toString();
    }

    /**
     * Imprime un detalle línea por línea con índice y valor.
     */
    public void printDetailed() {
        System.out.println("Contenido detallado de la lista (índice: valor):");
        Node<T> curr = head;
        int idx = 0;
        while (curr != null) {
            System.out.println("  " + idx + ": " + curr.data);
            curr = curr.next;
            idx++;
        }
        if (idx == 0) System.out.println("  <lista vacía>");
    }
}

