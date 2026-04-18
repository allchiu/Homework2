package decorator;

import core.MyIterator;

public class IteratorDecoratorLogging<T> implements IteratorDecorator<T> {
    private final MyIterator<T> wrapped;

    public IteratorDecoratorLogging(MyIterator<T> wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public boolean hasNext() {
        return wrapped.hasNext();
    }

    @Override
    public T next() {
        T value = wrapped.next();
        System.out.println("Accessed: " + value);
        return value;
    }

    @Override
    public void remove() {
        wrapped.remove();
    }
}
