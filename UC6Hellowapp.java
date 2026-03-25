public class UC6Hellowapp {
    public static void main(String[] args) {

        // If no arguments are provided
        if (args.length == 0) {
            System.out.println("Hello, World!");
            return;
        }

        // Build greeting for multiple names
        String greeting = "Hello, ";

        for (String name : args) {
            greeting += name + ", ";
        }

        // Remove the trailing ", " using substring
        greeting = greeting.substring(0, greeting.length() - 2);

        // Print final greeting
        System.out.println(greeting + "!");
    }
}