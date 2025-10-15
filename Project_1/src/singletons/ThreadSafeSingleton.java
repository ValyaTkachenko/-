package singletons;

/**
 * Thread-safe Singleton.
 * Використовує synchronized для потокобезпеки.
 * Повільніший, але безпечний для багатопотокового середовища.
 */
public class ThreadSafeSingleton {
    private static ThreadSafeSingleton instance;

    private ThreadSafeSingleton() {
        System.out.println("ThreadSafeSingleton created");
    }

    public static synchronized ThreadSafeSingleton getInstance() {
        if (instance == null) {
            instance = new ThreadSafeSingleton();
        }
        return instance;
    }

    public void showMessage() {
        System.out.println("ThreadSafeSingleton is working!");
    }
}
