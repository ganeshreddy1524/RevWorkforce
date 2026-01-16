package RevWorkForce.util;

import java.util.Scanner;

public class InputUtil {
    private static final Scanner sc = new Scanner(System.in);

    public static String readString(String msg) {
        System.out.print(msg);
        return sc.nextLine();
    }

    public static int readInt(String msg) {
        System.out.print(msg);
        return Integer.parseInt(sc.nextLine());
    }
}
