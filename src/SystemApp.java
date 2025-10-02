
public class SystemApp {
    public static void main(String[] args) {
        System.out.println(System.getenv("JAVA_HOME"));
        System.out.println(System.currentTimeMillis());
        System.out.println(System.nanoTime());
        System.gc();
        System.exit(999);
    }
}
