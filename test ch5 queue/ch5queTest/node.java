package ch5queTest;

import ch5queue.emptyqueexption;

public class node<T> {
    //NODE CLASS
    //private static class nodee{

    private node<T> nexet;
    private T elements;

    public node(T elements) {
        this.nexet = null;
        this.elements = elements;
    }

    public node<T> getNexet() {
        return nexet;
    }

    public void setNexet(node<T> nexet) {
        this.nexet = nexet;
    }

    public T getElements() {
        return elements;
    }

    public void setElements(T elements) {
        this.elements = elements;
    }


}