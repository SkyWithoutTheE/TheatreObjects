import java.lang.IO;
import java.util.ArrayList;
//import java.util.Locale;

public class Session {

    //  Credit to WhiteFang34 and SergeyB on stackoverflow for the final ANSI colors idea
    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_BLACK = "\u001B[30m";
    public static final String ANSI_RED = "\u001B[31m";
    public static final String ANSI_GREEN = "\u001B[32m";
    public static final String ANSI_YELLOW = "\u001B[33m";
    public static final String ANSI_BLUE = "\u001B[34m";
    public static final String ANSI_PURPLE = "\u001B[35m";
    public static final String ANSI_CYAN = "\u001B[36m";
    public static final String ANSI_WHITE = "\u001B[37m";

    private static ArrayList<Show> shows = new ArrayList<Show>();

    public static void runSession() {
        System.out.println(ANSI_CYAN + "_*_*_TheatreObjects_*_*_" + ANSI_RESET);
        System.out.println("Hello there! This is a program for planning out a theatrical show.");
        System.out.println("You can create a show, then add actors, props, and costumes to it.");
        System.out.println("This program can store information about items you may need for a theatrical production.");
        System.out.println("A " + ANSI_CYAN + "TheatreObject" + ANSI_RESET + " if you will.  " + ANSI_YELLOW + ";)" + ANSI_RESET);
        System.out.println("My apologies if you don't spell 'theatre' like that.");
        System.out.println("Anyways, lets start by making a show...");
        System.out.println("Hold on, is this your first time?\nIf you've been here before than I don't need to show you around.");
        System.out.println("Make sure to hit return or enter when you are done typing.");
        boolean firstTime = true;
        while (true) {
            System.out.println(ANSI_GREEN + "Is this you're first time using " + ANSI_CYAN + "TheatreObjects" + ANSI_GREEN + "?" + ANSI_RESET);
            String answer = IO.readln("Type yes or no\n");
            answer = answer.trim();
            answer = answer.toLowerCase();
            if (answer.equals("no")) {
                firstTime = false;
                System.out.println("Well off you go. Good luck! I can still help if you need it.\n\n\n");
                break;
            } else if (answer.equals("yes")){
                System.out.println("\n\n\nDon't worry, I will help.");
                break;
            } else {
                System.out.println(ANSI_RED + "Sorry, I didn't get that. Try again." + ANSI_RESET);
            }
        }

        if (firstTime) {
            System.out.println("You've seen this in my introduction, but I'll go into more detail now.");
            System.out.println("This program can store information related to multiple productions.");
            System.out.println("By creating a show, you can add props and costumes to it to use as a reference later.");
            System.out.println("You can use that information however you would like.");
            System.out.println("From here on out, my instructions will be in " + ANSI_PURPLE + "purple text " + ANSI_RESET);
            System.out.println("Prompts are in " + ANSI_GREEN + "green" + ANSI_RESET + ", choices are in " + ANSI_BLUE + "blue" + ANSI_RESET + ",");
            System.out.println("errors are in " + ANSI_RED + "red" + ANSI_RESET + " and general information is in you're default color.");
        }

        while (true) {
            System.out.println(ANSI_GREEN + "Choose an option:\n" + ANSI_BLUE);
            System.out.println("1. Select a show to work with.");
            System.out.println("2. Save to a file.");
            System.out.println("3. Import shows from file");
            System.out.println("4. Quit");
            if (firstTime) {
                System.out.println(ANSI_PURPLE + "Okay, lets start by making your first show. Type 1 to work with a show." + ANSI_RESET);
            }
            String answer = IO.readln();
            if (answer.equals("1")) {
                workWithShow(firstTime);
            } else if (answer.equals("2")) {
                saveToAFile(firstTime);
            } else if (answer.equals("3")) {
                importFromFile(firstTime);
            } else if (answer.equals("4")) {
                System.out.println("Bye!");
                return;
            } else {
                System.out.println(ANSI_RED + "Bad input. Try again. (Don't put the period after the number.)" + ANSI_RESET);
            }
        }
    }

    private static void workWithShow(boolean firstTime) {

    }

    private static void saveToAFile(boolean firstTime) {

    }

    private static void importFromFile(boolean firstTime) {

    }
}