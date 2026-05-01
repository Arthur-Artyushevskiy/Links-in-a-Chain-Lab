package org.example;


public class Node <T> {
    private Link<T> dataWrapper;
    private Node<T> nextNode;


    public Node(Link<T> data) {
        this.dataWrapper = data;
        this.nextNode = null;
    }


    public void setNext(Node<T> next) {
        this.nextNode = next;
    }


    public Node<T> next() {
        return this.nextNode;
    }

    public Link<T> getData() {
        return dataWrapper;
    }
}