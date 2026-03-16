package com.clinica.central.model;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.function.Predicate;

/**
 * Lista simplemente enlazada con operaciones básicas de inserción, búsqueda, eliminación y recorrido.
 */
public class SinglyLinkedList<T> implements Iterable<T> {
    private Node<T> head;
    private int size;

    public void addFirst(T value) {
        Node<T> n = new Node<>(value);
        n.setNext(head);
        head = n;
        size++;
    }

    public void addLast(T value) {
        Node<T> n = new Node<>(value);
        if (head == null) {
            head = n;
        } else {
            Node<T> cur = head;
            while (cur.getNext() != null) cur = cur.getNext();
            cur.setNext(n);
        }
        size++;
    }

    /** Elimina el primer elemento que satisfaga el predicado. Retorna true si elimina. */
    public boolean removeFirstMatch(Predicate<T> predicate) {
        if (head == null) return false;
        // Si el primero coincide
        if (predicate.test(head.getData())) {
            head = head.getNext();
            size--;
            return true;
        }
        // Búsqueda manteniendo referencia al anterior
        Node<T> prev = head;
        Node<T> cur = head.getNext();
        while (cur != null) {
            if (predicate.test(cur.getData())) {
                prev.setNext(cur.getNext());
                size--;
                return true;
            }
            prev = cur;
            cur = cur.getNext();
        }
        return false;
    }

    /** Busca el primer elemento que satisfaga el predicado, o null si no existe. */
    public T findFirst(Predicate<T> predicate) {
        Node<T> cur = head;
        while (cur != null) {
            if (predicate.test(cur.getData())) return cur.getData();
            cur = cur.getNext();
        }
        return null;
    }

    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<>() {
            Node<T> cur = head;
            @Override public boolean hasNext() { return cur != null; }
            @Override public T next() {
                if (cur == null) throw new NoSuchElementException();
                T data = cur.getData();
                cur = cur.getNext();
                return data;
            }
        };
    }

    /** Limpia la lista por completo. */
    public void clear() {
        head = null;
        size = 0;
    }
}