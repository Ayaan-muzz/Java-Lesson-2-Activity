public class operators {
    public static void main(String[] args) {
        int a = 10;
        int b = 5;
        int sum = a+b;
        int diff = a-b;
        int mult = a*b;
        int div = a/b;
        String magic = ("=========Magic========");
        System.out.println("=====Method 1====");
        System.out.println("Addition of A&B:" + sum);
        System.out.println("Subtraction of A&B" + diff);
        System.out.println("Division of A&B" + div);
        System.out.println("Multipication of A&B" + mult);System.out.println("=====Method 2====");
        System.out.println("Addition of A&B:" + (a+b));
        System.out.println("Subtraction of A&B" + (a-b));
        System.out.println("Division of A&B" + (a/b));
        System.out.println("Multipication of A&B" + (a*b));
    }
}