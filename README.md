# Homework2: Design Patterns

Demonstrates three design patterns:
- **Adapter**: EnumerationAdapter, IteratorAdapter (adapt legacy Enumeration to Iterator interface)
- **Decorator**: IteratorDecoratorLogging (adds logging without modifying iterators)
- **Factory**: FactoryProvider (creates appropriate iterators based on source type)

## Compile & Run
```bash
cd src && javac -d . $(find . -name "*.java") && java Main


