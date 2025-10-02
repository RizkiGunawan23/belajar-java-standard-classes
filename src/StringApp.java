
public class StringApp {
    public static void main(String[] args) {
        String name = "Rizki Gunawan";
        String nameLowercase = name.toLowerCase();
        String nameUppercase = name.toUpperCase();

        System.out.println(nameLowercase);
        System.out.println(nameUppercase);
        System.out.println(name.length());
        System.out.println(name.startsWith("Ri"));
        System.out.println(name.endsWith("wan"));

        String[] names = name.split(" ");
        for (String n : names)
            System.out.println(n);

        System.out.println("   ".isBlank());
        System.out.println("".isEmpty());
        System.out.println(name.charAt(4));

        char[] chars = name.toCharArray();
        for (char c : chars)
            System.out.print(c);
    }
}