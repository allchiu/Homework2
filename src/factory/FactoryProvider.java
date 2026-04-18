package factory;

import java.util.Enumeration;
import java.util.Iterator;
import core.MyIterator;

/**
 * Factory provider that hides concrete factory implementations from clients.
 * Clients only depend on this abstraction, not specific factories.
 */
public class FactoryProvider {
    
    /**
     * Creates an IteratorFactory based on the data source type and source object.
     * @param type The type of data source
     * @param source The actual data source (Enumeration or Iterator)
     * @return An IteratorFactory for the given source
     */
    @SuppressWarnings("unchecked")
    public static <T> IteratorFactory<T> createFactory(DataSourceType type, Object source) {
        if (source == null) {
            throw new IllegalArgumentException("Data source cannot be null");
        }
        
        switch (type) {
            case ENUMERATION:
                if (!(source instanceof Enumeration)) {
                    throw new IllegalArgumentException("Expected Enumeration for ENUMERATION type");
                }
                return new EnumerationConcreteFactory<>((Enumeration<T>) source);
                
            case ITERATOR:
                if (!(source instanceof Iterator)) {
                    throw new IllegalArgumentException("Expected Iterator for ITERATOR type");
                }
                return new IteratorConcreteFactory<>((Iterator<T>) source);
                
            default:
                throw new IllegalArgumentException("Unknown data source type: " + type);
        }
    }
}
