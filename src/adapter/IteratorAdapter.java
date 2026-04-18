package adapter;

import java.util.Iterator;
import core.MyIterator;

public class IteratorAdapter<T> implements MyIterator<T> {
    private final Iterator<T> iterator;

    public IteratorAdapter(Iterator<T> iterator) {
        if (iterator == null) {
            throw new IllegalArgumentException("Iterator cannot be null");
        }
        this.iterator = iterator;
    }

    public boolean hasNext() {
        return iterator.hasNext();
    }

    public T next() {
        return iterator.next();
    }

    public void remove() {
        try {
            iterator.remove();
        } catch (UnsupportedOperationException e) {
            throw new UnsupportedOperationException("Remove not supported by the underlying Iterator", e);
        }
    }
}
