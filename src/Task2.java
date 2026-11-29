public class Task2 {
    public static void main(String[] args) {
        byte b = 100;
        short s = 20000;
        int i = 1500000000;
        long l = 9000000000L;
        float f = 3.75f;
        double d = 123.456;
        char c = 'A';
        boolean flag = true;

        short bToShort = b;
        int sToInt = s;
        long iToLong = i;
        float lToFloat = l;
        double fToDouble = f;

        int dToInt = (int) d;

        int cToInt = c;

        String flagToString = String.valueOf(flag);

        System.out.println("byte: " + b + " → short: " + bToShort);
        System.out.println("short: " + s + " → int: " + sToInt);
        System.out.println("int: " + i + " → long: " + iToLong);
        System.out.println("long: " + l + " → float: " + lToFloat);
        System.out.println("float: " + f + " → double: " + fToDouble);
        System.out.println("double: " + d + " → int: " + dToInt);
        System.out.println("char: " + c + " → int: " + cToInt);
        System.out.println("boolean: " + flag + " → String: " + flagToString);
    }
}
