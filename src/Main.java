import java.util.*;

import core.Client;
import factory.IteratorFactory;
import factory.FactoryProvider;
import factory.DataSourceType;
import decorator.IteratorDecoratorLogging;
import core.MyIterator;

public class Main {
    
    // Process any iterator source through a common abstraction
    private static <T> void processIteratorSource(IteratorFactory<T> factory) {
        Client<T> client = new Client<>(factory);
        client.process();
    }

    public static void main(String[] args) {
        // Legacy Enumeration
        Vector<String> vector = new Vector<>(Arrays.asList("A", "B"));
        processIteratorSource(FactoryProvider.createFactory(DataSourceType.ENUMERATION, vector.elements()));
        
        // Modern Iterator
        List<String> list = Arrays.asList("X", "Y");
        processIteratorSource(FactoryProvider.createFactory(DataSourceType.ITERATOR, list.iterator()));
        
        // With logging decorator
        System.out.println("\nWith Logging using the Decorator Pattern:");
        Vector<String> vector2 = new Vector<>(Arrays.asList("A", "B"));
        IteratorFactory<String> factory = FactoryProvider.createFactory(DataSourceType.ENUMERATION, vector2.elements());
        MyIterator<String> logged = new IteratorDecoratorLogging<>(factory.create());
        while (logged.hasNext()) logged.next();
    }
}