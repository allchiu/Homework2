package adapter;

import java.util.Enumeration;
import core.MyIterator;

public class EnumerationAdapter<T> implements MyIterator<T> {
    private final Enumeration<T> enumeration;

    public EnumerationAdapter(Enumeration<T> enumeration) {
        if (enumeration == null) {
            throw new IllegalArgumentException("Enumeration cannot be null");
        }
        this.enumeration = enumeration;
    }

    public boolean hasNext() {
        return enumeration.hasMoreElements();
    }

    public T next() {
        return enumeration.nextElement();
    }

    public void remove() {
        throw new UnsupportedOperationException("Remove not supported for Enumeration");
    }
}
