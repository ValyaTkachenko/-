package singletons;

/**
 * Static Inner Class Singleton.
 * Лінива ініціалізація + потокобезпечність без synchronized.
 */
public class InnerClassSingleton {

    private InnerClassSingleton() {
        System.out.println("InnerClassSingleton created");
    }

    private static class Holder {
        private static final InnerClassSingleton INSTANCE = new InnerClassSingleton();
    }

    public static InnerClassSingleton getInstance() {
        return Holder.INSTANCE;
    }

    public void showMessage() {
        System.out.println("InnerClassSingleton is working!");
    }
}

