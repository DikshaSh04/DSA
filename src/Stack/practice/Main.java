package Stack.practice;

public class Main {
    public static void main(String[] args) throws Exception {
        CustomStack stack = new CustomStack(3);

        stack.push(48);
        stack.push(26);
        stack.push(15);

        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());

    }
}
