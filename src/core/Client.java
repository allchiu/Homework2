package core;

import factory.IteratorFactory;

public class Client<T> {
    private final MyIterator<T> iterator;

    // Constructor DI with factory
    public Client(IteratorFactory<T> factory) {
        this.iterator = factory.create();
    }

    public void process() {
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }
}
