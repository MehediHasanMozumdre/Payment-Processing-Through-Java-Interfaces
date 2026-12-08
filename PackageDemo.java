class MathHelper {
    public int square(int x) {
        return x * x;
    }
}

class StringHelper {
    public String toUpper(String s) {
        return s.toUpperCase();
    }
}

public class PackageDemo {
    public static void main(String[] args) {
        MathHelper m = new MathHelper();
        StringHelper s = new StringHelper();

        System.out.println("square of 6: " + m.square(6));
        System.out.println("Uppercase: " + s.toUpper("java programming"));
    }
}