public class Outputcolors {
    public static void main(String[] args) {
        // ANSI Color codes
        String reset = "\u001B[0m";
        String red = "\u001B[31m";
        String green = "\u001B[32m";
        String yellow = "\u001B[33m";
        String blue = "\u001B[34m";
        String purple = "\u001B[35m";
        String cyan = "\u001B[36m";
        String white = "\u001B[37m";

        System.out.println(red + "This text is red!" + reset);
        System.out.println(green + "This text is green!" + reset);
        System.out.println(yellow + "This text is yellow!" + reset);
        System.out.println(blue + "This text is blue!" + reset);
        System.out.println(purple = "This text is purprle!" + reset);
        System.out.println(cyan + "This text is cyan!" + reset);
        System.out.println(white + "This text is white!" + reset);


    }
}