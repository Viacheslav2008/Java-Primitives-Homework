import java.util.Scanner;

public class PrimitiveTypesProgram {
    public static void main(String[] args) {
        // 1. Інформація про всі примітивні типи
        System.out.println("Інформація про примітивні типи даних у Java:\n");

        System.out.println("byte:    " + Byte.SIZE + " біт, "
                + Byte.MIN_VALUE + " .. " + Byte.MAX_VALUE);
        System.out.println("short:   " + Short.SIZE + " біт, "
                + Short.MIN_VALUE + " .. " + Short.MAX_VALUE);
        System.out.println("int:     " + Integer.SIZE + " біт, "
                + Integer.MIN_VALUE + " .. " + Integer.MAX_VALUE);
        System.out.println("long:    " + Long.SIZE + " біт, "
                + Long.MIN_VALUE + " .. " + Long.MAX_VALUE);
        System.out.println("float:   " + Float.SIZE + " біт, "
                + Float.MIN_VALUE + " .. " + Float.MAX_VALUE);
        System.out.println("double:  " + Double.SIZE + " біт, "
                + Double.MIN_VALUE + " .. " + Double.MAX_VALUE);
        System.out.println("char:    " + Character.SIZE + " біт, "
                + (int) Character.MIN_VALUE + " .. " + (int) Character.MAX_VALUE);
        System.out.println("boolean: 1 біт (true / false)\n");

        // 2. Зчитування значень від користувача
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введіть byte: ");
        byte byteVal = Byte.parseByte(scanner.nextLine());
        System.out.println("Ви ввели byte: " + byteVal);

        System.out.print("Введіть short: ");
        short shortVal = Short.parseShort(scanner.nextLine());
        System.out.println("Ви ввели short: " + shortVal);

        System.out.print("Введіть int: ");
        int intVal = Integer.parseInt(scanner.nextLine());
        System.out.println("Ви ввели int: " + intVal);

        System.out.print("Введіть long: ");
        long longVal = Long.parseLong(scanner.nextLine());
        System.out.println("Ви ввели long: " + longVal);

        System.out.print("Введіть float: ");
        float floatVal = Float.parseFloat(scanner.nextLine());
        System.out.println("Ви ввели float: " + floatVal);

        System.out.print("Введіть double: ");
        double doubleVal = Double.parseDouble(scanner.nextLine());
        System.out.println("Ви ввели double: " + doubleVal);

        System.out.print("Введіть boolean (true/false): ");
        boolean boolVal = Boolean.parseBoolean(scanner.nextLine());
        System.out.println("Ви ввели boolean: " + boolVal);

        System.out.print("Введіть char: ");
        char charVal = scanner.nextLine().charAt(0);
        System.out.println("Ви ввели char: " + charVal);

        scanner.close();
    }
}
