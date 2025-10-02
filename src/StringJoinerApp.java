
import java.util.StringJoiner;

public class StringJoinerApp {
    public static void main(String[] args) {
        String[] names = { "Rizki", "Silent", "Gunawan" };
        StringJoiner joiner = new StringJoiner("||", "[", "]");

        for (String name : names)
            joiner.add(name);

        System.out.println(joiner.toString());
    }
}
