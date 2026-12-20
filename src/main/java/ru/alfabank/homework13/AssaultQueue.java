package ru.alfabank.homework13;

import java.util.LinkedList;

public class AssaultQueue {

    LinkedList<String> queue = new LinkedList<>();

    public void addRecruit(String name) {
        queue.addLast(name);
    }

    public String retreatCoward() {
        return queue.removeFirst();
    }

    public void printQueue() {
        System.out.println(queue);
    }

    @Override
    public String toString() {
        return "AssaultQueue{" +
                "queue=" + queue +
                '}';
    }

    public static void main(String[] args) {
        AssaultQueue mainQueue = new AssaultQueue();

        mainQueue.queue.add("1");
        mainQueue.queue.add("2");
        mainQueue.queue.add("3");
        mainQueue.queue.add("4");
        mainQueue.queue.add("5");

        mainQueue.retreatCoward();
        mainQueue.retreatCoward();
        mainQueue.addRecruit("Spock");
        mainQueue.addRecruit("Kirk");
        mainQueue.addRecruit("McCoy");
        mainQueue.printQueue();
    }

}
