package factory;

import core.MyIterator;

public interface IteratorFactory<T> {
    MyIterator<T> create();
}
