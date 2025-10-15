import singletons.*;

/**
 * Головний клас для демонстрації роботи різних реалізацій Singleton.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("\n--- Eager Singleton ---");
        EagerSingleton.getInstance().showMessage();

        System.out.println("\n--- Lazy Singleton ---");
        LazySingleton.getInstance().showMessage();

        System.out.println("\n--- Thread-safe Singleton ---");
        ThreadSafeSingleton.getInstance().showMessage();

        System.out.println("\n--- Double-checked Singleton ---");
        DoubleCheckedSingleton.getInstance().showMessage();

        System.out.println("\n--- Inner Class Singleton ---");
        InnerClassSingleton.getInstance().showMessage();
    }
}
