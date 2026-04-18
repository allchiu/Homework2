package factory;

import java.util.Iterator;
import adapter.IteratorAdapter;
import core.MyIterator;

public class IteratorConcreteFactory<T> implements IteratorFactory<T> {
    private final Iterator<T> iterator;

    public IteratorConcreteFactory(Iterator<T> iterator) {
        if (iterator == null) {
            throw new IllegalArgumentException("Iterator cannot be null");
        }
        this.iterator = iterator;
    }

    @Override
    public MyIterator<T> create() {
        return new IteratorAdapter<>(iterator);
    }
}
