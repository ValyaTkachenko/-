package singletons;

/**
 * LazySingleton — сінглтон з відкладеною ініціалізацією.
 * Об'єкт створюється тільки при першому виклику getInstance().
 * Не потокобезпечний.
 */

public class LazySingleton {

    private static LazySingleton instance;

    private LazySingleton() {
        System.out.println("LazySingleton created");
    }

    public static LazySingleton getInstance() {
        if (instance == null) { // створюємо при першому зверненні
            instance = new LazySingleton();
        }
        return instance;
    }

    public void showMessage() {
        System.out.println("LazySingleton is working!");
    }
}
