package singletons;

/**
 * Eager initialization Singleton.
 * Об'єкт створюється одразу при завантаженні класу.
 * Простий, але створюється завжди, навіть якщо не використовується.
 */
public class EagerSingleton {
    private static final EagerSingleton INSTANCE = new EagerSingleton();

    private EagerSingleton() {
        System.out.println("EagerSingleton created");
    }

    public static EagerSingleton getInstance() {
        return INSTANCE;
    }

    public void showMessage() {
        System.out.println("EagerSingleton is working!");
    }
}
