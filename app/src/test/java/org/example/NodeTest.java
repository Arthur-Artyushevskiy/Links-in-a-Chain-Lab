package org.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import org.junit.jupiter.api.Test;


public class NodeTest {

    @Test
    public void testNodeInitialization() {

        Link<String> gold = new Link<>("Gold");

        Node<String> node = new Node<>(gold);

        assertEquals("Gold", node.getData().getMaterial());
    }

    @Test
    public void testNodeConnection() {

        Node<String> first = new Node<>(new Link<>("First"));
        Node<String> second = new Node<>(new Link<>("Second"));

        first.setNext(second);

        assertEquals(second, first.next());

        assertEquals("Second", first.next().getData().getMaterial());
    }

    @Test
    public void testLinkedListTraversal() {

        Node<String> head = new Node<>(new Link<>("Head"));
        Node<String> middle = new Node<>(new Link<>("Middle"));
        Node<String> tail = new Node<>(new Link<>("Tail"));

        head.setNext(middle);
        middle.setNext(tail);


        Node<String> current = head;


        assertEquals("Head", current.getData().getMaterial());


        current = current.next();
        assertEquals("Middle", current.getData().getMaterial());

        current = current.next();
        assertEquals("Tail", current.getData().getMaterial());


        assertNull(current.next());
    }
}