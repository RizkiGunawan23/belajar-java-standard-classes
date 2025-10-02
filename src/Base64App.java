
import java.util.Base64;

public class Base64App {
    public static void main(String[] args) {
        String original = "Rizki Silent Gunawan";
        String encoded = Base64.getEncoder().encodeToString(original.getBytes());
        System.out.println(encoded);
        String decoded = new String(Base64.getDecoder().decode(encoded));
        System.out.println(decoded);
    }
}
