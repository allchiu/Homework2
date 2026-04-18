package core;

public interface MyIterator<T> {
    boolean hasNext();
    T next();

    default void remove() {
        throw new UnsupportedOperationException("Remove not supported");
    }
}
