package factory;

import java.util.Enumeration;
import adapter.EnumerationAdapter;
import core.MyIterator;

public class EnumerationConcreteFactory<T> implements IteratorFactory<T> {
    private final Enumeration<T> enumeration;

    public EnumerationConcreteFactory(Enumeration<T> enumeration) {
        if (enumeration == null) {
            throw new IllegalArgumentException("Enumeration cannot be null");
        }
        this.enumeration = enumeration;
    }

    @Override
    public MyIterator<T> create() {
        return new EnumerationAdapter<>(enumeration);
    }
}
