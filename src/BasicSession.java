import java.util.ArrayList;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.FileInputStream;
import java.io.EOFException;

public class BasicSession {
    private static ArrayList<Show> shows = new ArrayList<Show>();

    /*
    *  Note: Code is separated into methods for readability.
    *  runSession, showOptions, and the workWith methods print menus for the user to interact with.
    *  Methods including SpecificTheatreObject are called from the workWithSpecific classes as and are there to simplify code
    *  Methods saveToAFile and importFromFile do as suggested.
    *  Methods isANumber, isOption and isValidTextInput are helper methods
    */
    public static void runSession() {  //  Prints the initial introduction and main menu
        System.out.println("Welcome to TheatreObjects!");
        System.out.println("You can create a show, then add actors, props, and costumes to it.");
        System.out.println("This program can store information about items you may need for a theatrical production.");
        while (true) {
            System.out.println("\nChoose an option:");
            System.out.println("1. Select a show to work with");
            System.out.println("2. Save to a file");
            System.out.println("3. Import shows from file");
            System.out.println("4. Quit");
            String answer = IO.readln().trim();
            if (answer.equals("1")) {
                BasicSession.showOptions();
            } else if (answer.equals("2")) {
                BasicSession.saveToAFile();
            } else if (answer.equals("3")) {
                BasicSession.importFromFile();
            } else if (answer.equals("4")) {
                System.out.println("Bye! Good luck with the shows!");
                return;
            } else {
                System.out.println("Bad input. Try again. (Don't put the period after the number.)");
            }
        }
    }

    private static void showOptions() {  //  Gives the user options for shows (Option 1 from runSession)
        while (true) {
            String answer = "1";
            if (shows.isEmpty()) {
                System.out.println("Since no shows are stored, a new show will be created.");
            } else {
                System.out.println("\nChoose an option:");
                System.out.println("1. Create new show.");
                System.out.println("2. Remove a show.");
                for (int i = 3; i <= shows.size() + 2; i++) {
                    System.out.println("" + i + ". Work with the show: " + shows.get(i - 3).getTitle());
                }
                System.out.println("" + (shows.size() + 3) + ". Go back to main menu.");
                answer = IO.readln().trim();
            }
            if (answer.equals("1")) {
                String title = "";
                while (title.equals("")) {
                    System.out.println("What would you like to name this show?");
                    String temp = IO.readln().trim();
                    if (BasicSession.isValidTextInput(temp)) {
                        title = temp;
                    }
                }
                int scenes = -1;
                System.out.println("How many scenes are in the show?");
                System.out.println("If you don't know, type anything that isn't a whole number and this show will default to 10.");
                System.out.println("You can change the number of scenes at a later point.");
                while (scenes == -1) {
                    String temp = IO.readln().trim();
                    if (temp.equals("")) {
                        System.out.println("Error. Something should be entered.");
                        System.out.println("How many scenes are in the show?");
                    } else if (BasicSession.isANumber(temp, "int")) {
                        scenes = Integer.parseInt(temp);
                    } else {
                        scenes = 10;
                    }
                }
                shows.add(new Show(title, scenes));
                System.out.println("New show created.");
            } else if (answer.equals("2")) {
                System.out.println("Choose a show to delete by entering its number.");
                System.out.println("Warning: This action cannot be undone.");
                for (int i = 1; i <= shows.size(); i++) {
                    System.out.println("" + i + ". " + shows.get(i - 1).getTitle());
                }
                String temp = IO.readln().trim();
                if (!BasicSession.isOption(temp, shows.size())) {
                    System.out.println("Invalid input. Returning to show options.");
                } else {
                    System.out.println("Are you sure you want to delete this show? Type the number again to confirm.");
                    String temp2 = IO.readln().trim();
                    if (temp.equals(temp2)) {
                        shows.remove(Integer.parseInt(temp) - 1);
                        System.out.println("Show deleted");
                    }
                }
            } else if (answer.equals("" + (shows.size() + 3))) {
                System.out.println("Returning to main menu.\n\n\n");
                return;
            } else if (!BasicSession.isOption(answer, shows.size() + 3)) {
                System.out.println("Inproper input. Try again.");
            } else {
                Show working = shows.get(Integer.parseInt(answer) - 3);
                System.out.println("Working with show: " + working.getTitle());
                BasicSession.workWithShow(working);
            }
        }
    }

    private static void workWithShow(Show working) {
        while (true) {
            System.out.println("\nChoose an option:");
            System.out.println("1. Work with stored actors.");
            System.out.println("2. Work with stored props.");
            System.out.println("3. Work with stored costumes.");
            System.out.println("4. Work with stored sets.");
            System.out.println("5. Update title.");
            System.out.println("6. Update number of scenes.");
            System.out.println("7. See the show formatted as text.");
            System.out.println("8. Save show text to a text file.");
            System.out.println("9. Return to shows menu.");
            String answer = IO.readln().trim();
            if (answer.equals("1")) {
                BasicSession.workWithActors(working);
            } else if (answer.equals("2")) {
                BasicSession.workWithProps(working);
            } else if (answer.equals("3")) {
                BasicSession.workWithCostumes(working);
            } else if (answer.equals("4")) {
                BasicSession.workWithSets(working);
            } else if (answer.equals("5")) {
                System.out.println("What would you like to rename the show to?");
                String newTitle = IO.readln().trim();
                if (newTitle.equals("")) {
                    System.out.println("Invalid input. Returning to show.");
                } else if (BasicSession.isANumber(newTitle, "none")) {
                    System.out.println("Error. Number possibly entered by mistake. Enter again to confirm.");
                    System.out.println("What would you like to rename the show to?");
                    String secondTemp = IO.readln().trim();
                    if (secondTemp.equals(newTitle)) {
                        System.out.println("The show: " + working.getTitle() + " has been renamed to " + newTitle);
                        working.setTitle(newTitle);
                    }
                } else {
                    System.out.println("The show: " + working.getTitle() + " has been renamed to " + newTitle);
                    working.setTitle(newTitle);
                }
            } else if (answer.equals("6")) {
                int scenes = -1;
                System.out.println("How many scenes are in the show?");
                System.out.println("If you don't know, type anything that isn't a whole number and this show will default to 10.");
                System.out.println("You can change the number of scenes at a later point.");
                while (scenes == -1) {
                    String temp = IO.readln().trim();
                    if (temp.equals("")) {
                        System.out.println("Error. Something should be entered.");
                        System.out.println("How many scenes are in the show?");
                    } else if (BasicSession.isANumber(temp, "int")) {
                        scenes = Integer.parseInt(temp);
                    } else {
                        scenes = 10;
                    }
                }
                working.setNumScenes(scenes);
            } else if (answer.equals("7")) {
                System.out.println(working);
            } else if (answer.equals("8")) {
                while (true) {
                    System.out.println("Please name the text file you would like to save the text to.");
                    System.out.println("You can also type 'cancel' to cancel.");
                    String fileName = IO.readln().trim();
                    if (fileName.toLowerCase().equals("cancel")) {
                        System.out.println("Cancelling operation.");
                        break;
                    } else if (fileName.indexOf(".txt") != fileName.length() - 4) {
                        System.out.println("Invalid input. Please try again.");
                    } else {
                        try {
                            working.saveAsText(fileName);
                        } catch (IOException e) {
                            System.out.println("There was an error related to making or printing the file.");
                        }
                        break;
                    }
                }
            } else if (answer.equals("9")) {
                System.out.println("Returning to shows menu.");
                return;
            }
        }
    }

    private static void workWithActors(Show working) {
        while (true) {
            System.out.println("\nChoose an option:");
            System.out.println("1. See actors.");
            System.out.println("2. Add an actor.");
            System.out.println("3. Remove an actor.");
            System.out.println("4. Return to show.");
            String actorAnswer = IO.readln().trim();
            if (actorAnswer.equals("1")) {
                if (working.actorsIsEmpty()) {
                    System.out.println("There are no actors to show.");
                } else {
                    working.printActors();
                }
            } else if (actorAnswer.equals("2")) {
                System.out.println("What is the name of the actor you would like to add?");
                String actor = IO.readln().trim();
                if (actor.equals("") || BasicSession.isANumber(actor, "none")) {
                    System.out.println("Invalid input. Returning to actor menu.");
                } else {
                    working.addActor(actor);
                }
            } else if (actorAnswer.equals("3")) {
                if (working.actorsIsEmpty()) {
                    System.out.println("There are no actors to remove.");
                } else {
                    System.out.println("Select an actor to remove.");
                    working.printActors();
                    String toRemove = IO.readln().trim();
                    if (!BasicSession.isOption(toRemove, working.getActorsSize())) {
                        System.out.println("Invalid input. Returning to actor menu.");
                    } else {
                        String removed = working.getActor(Integer.parseInt(toRemove) - 1);
                        working.removeActor(Integer.parseInt(toRemove) - 1);
                        System.out.println(removed + " removed.");
                    }
                }
            } else if (actorAnswer.equals("4")) {
                System.out.println("Returning to the show.");
                return;
            } else {
                System.out.println("Invalid input. Please try again.");
            }
        }
    }

    private static String typeToString(TheatreObject object) {
        String type = "";
        if (object instanceof Prop) {
            type = "prop";
        } else if (object instanceof Costume) {
            type = "costume";
        } else if (object instanceof Set) {
            type = "set";
        }
        return type;
    }

    private static void nameSpecificTheatreObject(TheatreObject object) {
        String type = BasicSession.typeToString(object);
        System.out.println("Enter the new name of the " + type + ".");
        String name = IO.readln().trim();
        if (BasicSession.isValidTextInput(name)) {
            System.out.println(object.getName() + " is now called " + name);
            object.setName(name);
        } else {
            System.out.println("Invalid input. Returning to " + type + " menu.");
        }
    }

    private static void describeSpecificTheatreObject(TheatreObject object) {
        String type = BasicSession.typeToString(object);
        System.out.println("Enter a description of the " + type + ".");
        String description = IO.readln().trim();
        if (BasicSession.isValidTextInput(description)) {
            object.setDescription(description);
            System.out.println("Description updated.");
        } else {
            System.out.println("Invalid input. Returning to " + object + " menu.");
        }
    }

    private static void sourceSpecificTheatreObject(TheatreObject object) {
        String type = BasicSession.typeToString(object);
        System.out.println("Enter a source for the " + type + ".");
        String source = IO.readln().trim();
        if (BasicSession.isValidTextInput(source)) {
            object.setSource(source);
            System.out.println("Source updated.");
        } else {
            System.out.println("Invalid input. Returning to " + type + " menu.");
        }
    }

    private static void addUseSpecificTheatreObject(TheatreObject object, Show working) {
        String type = BasicSession.typeToString(object);
        System.out.println("Will this " + type + " be handled by stage crew or an actor?");
        System.out.println("1. Stage Crew\n2. Actor");
        String actor = IO.readln().trim();
        if (actor.equals("1")) {
            actor = "Stage Crew";
        } else if (actor.equals("2")) {
            if (working.actorsIsEmpty()) {
                System.out.println("Actors need to be added before this use can be. Returning to " + type + " menu.");
                return;
            }
            System.out.println("Which actor will use this " + type + "?");
            working.printActors();
            actor = IO.readln().trim();
            if (!BasicSession.isOption(actor, working.getActorsSize())) {
                System.out.println("Invalid input. Returning to " + type + " menu.");
                return;
            }
        } else {
            System.out.println("Invalid input. Returning to " + type + " menu.");
        }
        System.out.println("There are " + working.getNumScenes() + " scenes in this show. Which one is this use for?");
        System.out.println("Enter a number.");
        String scene = IO.readln().trim();
        if (!BasicSession.isOption(scene, working.getNumScenes())) {
            System.out.println("Invalid input. Returning to " + type + " menu.");
            return;
        }
        System.out.println("\nIs the " + type + " brought on or offstage by someone other than who uses it?");
        System.out.println("1. Yes\n2. No");
        String known = IO.readln().trim();
        if (!BasicSession.isOption(known, 2)) {
            object.addUse(new Use(actor, Integer.parseInt(scene)));
            System.out.println("Invalid input. Adding use without people bringing in or out. You may update it in the " + type + " menu.");
            return;
        } else {
            if (known.equals("1")) {
                System.out.println("Which actor will bring this " + type + " on stage?");
                working.printActors();
                String personIn = IO.readln().trim();
                if (!BasicSession.isOption(personIn, working.getActorsSize())) {
                    System.out.println("Invalid input. Adding use without people bringing in or out. You may update it in the " + type + " menu.");
                    object.addUse(new Use(actor, Integer.parseInt(scene)));
                } else {
                    System.out.println("Which actor will bring this " + type + " off stage?");
                    working.printActors();
                    String personOut = IO.readln().trim();
                    if (!BasicSession.isOption(personOut, working.getActorsSize())) {
                        System.out.println("Invalid input. Adding use without people bringing in or out. You may update it in the " + type + " menu.");
                        object.addUse(new Use(actor, Integer.parseInt(scene)));
                    } else {
                        object.addUse(new Use(actor, Integer.parseInt(scene), personIn, personOut));
                        System.out.println("Use added.");
                    }
                }
            } else {
                object.addUse(new Use(actor, Integer.parseInt(scene)));
                System.out.println("Use added.");
            }
        }
    }

    private static void modifyUseSpecificTheatreObject(TheatreObject object, Show working) {
        String type = BasicSession.typeToString(object);
        if (object.getUsesSize() == 0) {
            System.out.println("There are no uses to modify.");
        } else {
            System.out.println("Choose which use to modify.");
            object.printUses();
            String modify = IO.readln().trim();
            if (BasicSession.isOption(modify, object.getUsesSize())) {
                Use use = object.getUse(Integer.parseInt(modify) - 1);
                while (true) {
                    System.out.println("What part would you like to modify?");
                    System.out.println("1. Actor: " + use.getActor());
                    System.out.println("2. Scene: " + use.getScene());
                    if (use.getPersonIn() != null) {
                        System.out.println("3. Person bringing " + type + " in: " + use.getPersonIn());
                    } else {
                        System.out.println("3. Person bringing " + type + " in: No one inputted.");
                    }
                    if (use.getPersonOut() != null) {
                        System.out.println("4. Person bringing " + type + " out: " + use.getPersonOut());
                    } else {
                        System.out.println("4. Person bringing " + type + " out: No one inputted");
                    }
                    System.out.println("5. Cancel");
                    String action = IO.readln().trim();
                    if (!BasicSession.isOption(action, 5)) {
                        System.out.println("Invalid input. Please try again.");
                    } else {
                        switch (action) {
                            case "1":
                                System.out.println("Will this " + type + " be handled by stage crew or an actor?");
                                System.out.println("1. Stage Crew\n2. Actor");
                                String changedActor = IO.readln().trim();
                                if (changedActor.equals("1")) {
                                    changedActor = "Stage Crew";
                                } else if (changedActor.equals("2")) {
                                    if (working.actorsIsEmpty()) {
                                        System.out.println("Actors need to be added before this use can be.");
                                        break;
                                    }
                                    System.out.println("Which actor will use this " + type + "?");
                                    working.printActors();
                                    changedActor = IO.readln().trim();
                                    if (!BasicSession.isOption(changedActor, working.getActorsSize())) {
                                        System.out.println("Invalid input. Returning to " + type + " menu.");
                                        break;
                                    }
                                } else {
                                    System.out.println("Invalid input. Returning to " + type + " menu.");
                                    break;
                                }
                                use.setActor(changedActor);
                                break;
                            case "2":
                                System.out.println("There are " + working.getNumScenes() + " scenes in this show. Which one is this use for?");
                                System.out.println("Enter a number.");
                                String changedScene = IO.readln().trim();
                                if (!BasicSession.isOption(changedScene, working.getNumScenes())) {
                                    System.out.println("Invalid input. Returning to " + type + " menu.");
                                    break;
                                }
                                use.setScene(Integer.parseInt(changedScene));
                                break;
                            case "3":
                                System.out.println("Will this " + type + " be brought in by stage crew or an actor?");
                                System.out.println("1. Stage Crew\n2. Actor");
                                String changedPersonIn = IO.readln().trim();
                                if (changedPersonIn.equals("1")) {
                                    changedPersonIn = "Stage Crew";
                                } else if (changedPersonIn.equals("2")) {
                                    if (working.actorsIsEmpty()) {
                                        System.out.println("Actors need to be added before this use can be.");
                                        break;
                                    }
                                    System.out.println("Which actor will bring in this " + type + "?");
                                    working.printActors();
                                    changedPersonIn = IO.readln().trim();
                                    if (!BasicSession.isOption(changedPersonIn, working.getActorsSize())) {
                                        System.out.println("Invalid input. Returning to " + type + " menu.");
                                        break;
                                    }
                                } else {
                                    System.out.println("Invalid input. Returning to " + type + " menu.");
                                    break;
                                }
                                use.setPersonIn(changedPersonIn);
                                break;
                            case "4":
                                System.out.println("Will this " + type + " be brought out by stage crew or an actor?");
                                System.out.println("1. Stage Crew\n2. Actor");
                                String changedPersonOut = IO.readln().trim();
                                if (changedPersonOut.equals("1")) {
                                    changedPersonOut = "Stage Crew";
                                } else if (changedPersonOut.equals("2")) {
                                    if (working.actorsIsEmpty()) {
                                        System.out.println("Actors need to be added before this use can be.");
                                        break;
                                    }
                                    System.out.println("Which actor will bring out this " + type + "?");
                                    working.printActors();
                                    changedPersonOut = IO.readln().trim();
                                    if (!BasicSession.isOption(changedPersonOut, working.getActorsSize())) {
                                        System.out.println("Invalid input. Returning to " + type + " menu.");
                                        break;
                                    }
                                } else {
                                    System.out.println("Invalid input. Returning to " + type + " menu.");
                                    break;
                                }
                                use.setPersonOut(changedPersonOut);
                                break;
                            case "5":
                                System.out.println("Cancelling operation. Returning to " + type + " menu.");
                                break;
                            default:
                                System.out.println("Invalid input. Returning to " + type + " menu.");
                                break;

                        }
                    }
                }
            } else {
                System.out.println("Invalid input. Returning to " + type + " menu.");
            }
        }
    }

    private static void removeUseSpecificTheatreObject(TheatreObject object) {
        String type = BasicSession.typeToString(object);
        if (object.getUsesSize() == 0) {
            System.out.println("There are no uses to remove.");
        } else {
            System.out.println("Choose which use to remove.");
            System.out.println("Be careful because this cannot be undone.");
            object.printUses();
            String remove = IO.readln().trim();
            if (BasicSession.isOption(remove, object.getUsesSize())) {
                System.out.println("Are you sure you want to delete this use? Type the same number to confirm.");
                String removeSecond = IO.readln().trim();
                if (remove.equals(removeSecond)) {
                    object.removeUse(Integer.parseInt(remove) - 1);
                    System.out.println("Use removed.");
                }
            } else {
                System.out.println("Invalid input. Returning to " + type + " menu.");
            }
        }
    }

    private static void addMaterialSpecificTheatreObject(TheatreObject object) {
        String type = BasicSession.typeToString(object);
        System.out.println("Please type what material you would like to add.");
        String material = IO.readln();
        if (BasicSession.isValidTextInput(material)) {
            object.addMaterial(material);
            System.out.println("Material added.");
        } else {
            System.out.println("Invalid input. Returning to " + type + " menu.");
        }
    }

    private static void removeMaterialSpecificTheatreObject(TheatreObject object) {
        String type = BasicSession.typeToString(object);
        if (object.getMaterialsSize() == 0) {
            System.out.println("There are no materials to remove.");
        } else {
            System.out.println("Choose which material to remove.");
            System.out.println("Be careful because this cannot be undone.");
            object.printMaterials();
            String remove = IO.readln().trim();
            if (BasicSession.isOption(remove, object.getMaterialsSize())) {
                System.out.println("Are you sure you want to delete this material? Type the same number to confirm.");
                String removeSecond = IO.readln().trim();
                if (remove.equals(removeSecond)) {
                    object.removeMaterial(Integer.parseInt(remove) - 1);
                    System.out.println("Material removed.");
                }
            } else {
                System.out.println("Invalid input. Returning to " + type + " menu.");
            }
        }
    }

    private static void addNoteSpecificTheatreObject(TheatreObject object) {
        String type = BasicSession.typeToString(object);
        System.out.println("Please type the note you would like to add.");
        String note = IO.readln();
        if (BasicSession.isValidTextInput(note)) {
            object.addNote(note);
            System.out.println("Note added.");
        } else {
            System.out.println("Invalid input. Returning to " + type + " menu.");
        }
    }

    private static void removeNoteSpecificTheatreObject(TheatreObject object) {
        String type = BasicSession.typeToString(object);
        if (object.getNotesSize() == 0) {
            System.out.println("There are no notes to remove.");
        } else {
            System.out.println("Choose which note to remove.");
            System.out.println("Be careful because this cannot be undone.");
            object.printNotes();
            String remove = IO.readln().trim();
            if (BasicSession.isOption(remove, object.getNotesSize())) {
                System.out.println("Are you sure you want to delete this note? Type the same number to confirm.");
                String removeSecond = IO.readln().trim();
                if (remove.equals(removeSecond)) {
                    object.removeNote(Integer.parseInt(remove) - 1);
                    System.out.println("Note removed.");
                }
            } else {
                System.out.println("Invalid input. Returning to " + type + " menu.");
            }
        }
    }

    private static void workWithProps(Show working) {
        while (true) {
            System.out.println("\nChoose an option:");
            System.out.println("1. See simple list of props.");
            System.out.println("2. See detailed list of props.");
            System.out.println("3. Add a prop.");
            System.out.println("4. Remove a prop.");
            System.out.println("5. Work with a prop.");
            System.out.println("6. Return to show.");
            String answer = IO.readln().trim();
            if (answer.equals("1")) {
                if (working.propsIsEmpty()) {
                    System.out.println("There are no props for this show yet.");
                } else {
                    working.printPropsSimple();
                }
            } else if (answer.equals("2")) {
                if (working.propsIsEmpty()) {
                    System.out.println("There are no props for this show yet.");
                } else {
                    working.printPropsDetailed();
                }
            } else if (answer.equals("3")) {
                System.out.println("Enter the name of the new prop.");
                String name = IO.readln().trim();
                if (!BasicSession.isValidTextInput(name)) {
                    System.out.println("Invalid input. Returning to props menu.");
                } else {
                    System.out.println("\nEnter a number to choose the size of the prop.");
                    System.out.println("1. Extra Small");
                    System.out.println("2. Small");
                    System.out.println("3. Medium");
                    System.out.println("4. Large");
                    System.out.println("5. Extra Large");
                    System.out.println("6. Unsure");
                    String size = IO.readln().trim();
                    switch (size) {
                        case "1":
                            size = "Extra Small";
                            working.addProp(new Prop(name, size));
                            break;
                        case "2":
                            size = "Small";
                            working.addProp(new Prop(name, size));
                            break;
                        case "3":
                            size = "Medium";
                            working.addProp(new Prop(name, size));
                            break;
                        case "4":
                            size = "Large";
                            working.addProp(new Prop(name, size));
                            break;
                        case "5":
                            size = "Extra Large";
                            working.addProp(new Prop(name, size));
                            break;
                        case "6":
                            size = "Medium";
                            working.addProp(new Prop(name, size));
                            break;
                        default:
                            System.out.println("Invalid input. Returning to props menu.");
                            break;
                    }
                }
            } else if (answer.equals("4")) {
                if (working.propsIsEmpty()) {
                    System.out.println("There are no props to remove.");
                } else {
                    System.out.println("Select a prop to remove.");
                    working.printPropsSimple();
                    String toRemove = IO.readln().trim();
                    if (!(BasicSession.isOption(toRemove, working.getPropsSize()))) {
                        System.out.println("Invalid input. Returning to prop menu.");
                    } else {
                        String removed = working.getProp(Integer.parseInt(toRemove) - 1).getName();
                        working.removeProp(Integer.parseInt(toRemove) - 1);
                        System.out.println(removed + " removed.");
                    }
                }
            } else if (answer.equals("5")) {
                System.out.println("Choose a prop to work with.");
                working.printPropsSimple();
                String propAnswer = IO.readln().trim();
                if (BasicSession.isOption(propAnswer, working.getPropsSize())) {
                    Prop prop = working.getProp(Integer.parseInt(propAnswer) - 1);
                    BasicSession.workWithSpecificProp(prop, working);
                } else {
                    System.out.println("Invalid input. Returning to props menu.");
                }
            } else if (answer.equals("6")) {
                System.out.println("Returning to the show.");
                return;
            } else {
                System.out.println("Invalid input. Please try again.");
            }
        }
    }

    private static void workWithSpecificProp(Prop prop, Show working) {
        while (true) {
            System.out.println("\nSelect an option:");
            System.out.println("1. See detailed information on prop.");
            System.out.println("2. Update name.");
            System.out.println("3. Update description.");
            System.out.println("4. Update source. (Where prop originally came from)");
            System.out.println("5. Update size.");
            System.out.println("6. Add use.");
            System.out.println("7. Modify use.");
            System.out.println("8. Remove use.");
            System.out.println("9. Add material.");
            System.out.println("10. Remove material.");
            System.out.println("11. Add note");
            System.out.println("12. Remove note");
            System.out.println("13. Return to props menu.");
            String answer = IO.readln().trim();
            switch (answer) {
                case "1":
                    System.out.println(prop.toStringDetailed());
                    break;
                case "2":
                    BasicSession.nameSpecificTheatreObject(prop);
                    break;
                case "3":
                    BasicSession.describeSpecificTheatreObject(prop);
                    break;
                case "4":
                    BasicSession.sourceSpecificTheatreObject(prop);
                    break;
                case "5":
                    System.out.println("\nEnter a number to choose the size of the prop.");
                    System.out.println("1. Extra Small");
                    System.out.println("2. Small");
                    System.out.println("3. Medium");
                    System.out.println("4. Large");
                    System.out.println("5. Extra Large");
                    System.out.println("6. Unsure");
                    String size = IO.readln().trim();
                    switch (size) {
                        case "1":
                            size = "Extra Small";
                            prop.setSize(size);
                            break;
                        case "2":
                            size = "Small";
                            prop.setSize(size);
                            break;
                        case "3":
                            size = "Medium";
                            prop.setSize(size);
                            break;
                        case "4":
                            size = "Large";
                            prop.setSize(size);
                            break;
                        case "5":
                            size = "Extra Large";
                            prop.setSize(size);
                            break;
                        case "6":
                            size = "Medium";
                            prop.setSize(size);
                            break;
                        default:
                            System.out.println("Invalid input. Returning to prop menu.");
                            break;
                    }
                case "6":
                    BasicSession.addUseSpecificTheatreObject(prop, working);
                    break;
                case "7":
                    BasicSession.modifyUseSpecificTheatreObject(prop, working);
                    break;
                case "8":
                    BasicSession.removeUseSpecificTheatreObject(prop);
                    break;
                case "9":
                    BasicSession.addMaterialSpecificTheatreObject(prop);
                    break;
                case "10":
                    BasicSession.removeMaterialSpecificTheatreObject(prop);
                    break;
                case "11":
                    BasicSession.addNoteSpecificTheatreObject(prop);
                    break;
                case "12":
                    BasicSession.removeNoteSpecificTheatreObject(prop);
                    break;
                case "13":
                    System.out.println("Returning to props menu.");
                    return;
                default:
                    System.out.println("Invalid input. Please try again.");
                    break;
            }
        }
    }

    private static void workWithCostumes(Show working) {
        while (true) {
            System.out.println("\nChoose an option:");
            System.out.println("1. See simple list of costumes.");
            System.out.println("2. See detailed list of costumes.");
            System.out.println("3. Add a costume.");
            System.out.println("4. Remove a costume.");
            System.out.println("5. Work with a costume.");
            System.out.println("6. Return to show.");
            String answer = IO.readln().trim();
            if (answer.equals("1")) {
                if (working.costumesIsEmpty()) {
                    System.out.println("There are no costumes for this show yet.");
                } else {
                    working.printCostumesSimple();
                }
            } else if (answer.equals("2")) {
                if (working.costumesIsEmpty()) {
                    System.out.println("There are no costumes for this show yet.");
                } else {
                    working.printCostumesDetailed();
                }
            } else if (answer.equals("3")) {
                System.out.println("Enter the name of the new costume.");
                String name = IO.readln().trim();
                if (name.equals("") || BasicSession.isANumber(name, "none")) {
                    System.out.println("Invalid input. Returning to costumes menu.");
                } else {
                    System.out.println("Enter the closet the costume will be stored in.");
                    System.out.println("If you don't know, type 'unknown'.");
                    String closet = IO.readln().trim();
                    if (!BasicSession.isValidTextInput(closet)) {
                        System.out.println("Invalid input. Returning to costumes menu.");
                    } else {
                        if (closet.toLowerCase().equals("unknown")) {
                            closet = "(Closet unknown)";
                        }
                        working.addCostume(new Costume(name, closet));
                        System.out.println("Costume added.");
                    }
                }
            } else if (answer.equals("4")) {
                if (working.costumesIsEmpty()) {
                    System.out.println("There are no costumes to remove.");
                } else {
                    System.out.println("Select a costume to remove.");
                    working.printCostumesSimple();
                    String toRemove = IO.readln().trim();
                    if (!(BasicSession.isOption(toRemove, working.getCostumesSize()))) {
                        System.out.println("Invalid input. Returning to costumes menu.");
                    } else {
                        String removed = working.getCostume(Integer.parseInt(toRemove) - 1).getName();
                        working.removeCostume(Integer.parseInt(toRemove) - 1);
                        System.out.println(removed + " removed.");
                    }
                }
            } else if (answer.equals("5")) {
                System.out.println("Choose a costume to work with.");
                working.printCostumesSimple();
                String costumeAnswer = IO.readln().trim();
                if (BasicSession.isOption(costumeAnswer, working.getCostumesSize())) {
                    Costume costume = working.getCostume(Integer.parseInt(costumeAnswer) - 1);
                    BasicSession.workWithSpecificCostume(costume, working);
                } else {
                    System.out.println("Invalid input. Returning to costumes menu.");
                }
            } else if (answer.equals("6")) {
                System.out.println("Returning to the show.");
                return;
            } else {
                System.out.println("Invalid input. Please try again.");
            }
        }
    }

    private static void workWithSpecificCostume(Costume costume, Show working) {
        while (true) {
            System.out.println("\nSelect an option:");
            System.out.println("1. See detailed information on costume.");
            System.out.println("2. Update name.");
            System.out.println("3. Update description.");
            System.out.println("4. Update source. (Where costume originally came from)");
            System.out.println("5. Update closet.");
            System.out.println("6. Add use.");
            System.out.println("7. Modify use.");
            System.out.println("8. Remove use.");
            System.out.println("9. Add material.");
            System.out.println("10. Remove material.");
            System.out.println("11. Add note");
            System.out.println("12. Remove note");
            System.out.println("13. Return to costumes menu.");
            String answer = IO.readln().trim();
            switch (answer) {
                case "1":
                    System.out.println(costume.toStringDetailed());
                    break;
                case "2":
                    BasicSession.nameSpecificTheatreObject(costume);
                    break;
                case "3":
                    BasicSession.describeSpecificTheatreObject(costume);
                    break;
                case "4":
                    BasicSession.sourceSpecificTheatreObject(costume);
                    System.out.println("Enter a source for the costume.");
                    break;
                case "5":
                    //  Updating closet
                    System.out.println("Enter the closet the costume will be stored in.");
                    System.out.println("If you don't know, type 'unknown'.");
                    String closet = IO.readln().trim();
                    if (!BasicSession.isValidTextInput(closet)) {
                        System.out.println("Invalid input. Returning to costume menu.");
                    } else {
                        if (closet.toLowerCase().equals("unknown")) {
                            closet = "(Closet unknown)";
                        }
                        costume.setCloset(closet);
                        System.out.println("Closet updated.");
                    }
                case "6":
                    BasicSession.addUseSpecificTheatreObject(costume, working);
                    break;
                case "7":
                    BasicSession.modifyUseSpecificTheatreObject(costume, working);
                    break;
                case "8":
                    BasicSession.removeUseSpecificTheatreObject(costume);

                    break;
                case "9":
                    BasicSession.addMaterialSpecificTheatreObject(costume);
                    break;
                case "10":
                    BasicSession.removeMaterialSpecificTheatreObject(costume);
                    break;
                case "11":
                    BasicSession.addNoteSpecificTheatreObject(costume);
                    break;
                case "12":
                    BasicSession.removeNoteSpecificTheatreObject(costume);
                    break;
                case "13":
                    System.out.println("Returning to costume menu.");
                    return;
                default:
                    System.out.println("Invalid input. Please try again.");
                    break;
            }
        }
    }

    private static void workWithSets(Show working) {
        while (true) {
            System.out.println("\nChoose an option:");
            System.out.println("1. See simple list of sets.");
            System.out.println("2. See detailed list of sets.");
            System.out.println("3. Add a set.");
            System.out.println("4. Remove a set.");
            System.out.println("5. Work with a set.");
            System.out.println("6. Return to show.");
            String answer = IO.readln().trim();
            if (answer.equals("1")) {
                if (working.setsIsEmpty()) {
                    System.out.println("There are no sets for this show yet.");
                } else {
                    working.printSetsSimple();
                }
            } else if (answer.equals("2")) {
                if (working.setsIsEmpty()) {
                    System.out.println("There are no sets for this show yet.");
                } else {
                    working.printSetsDetailed();
                }
            } else if (answer.equals("3")) {
                System.out.println("Enter the name of the new set.");
                String name = IO.readln().trim();
                if (!BasicSession.isValidTextInput(name)) {
                    System.out.println("Invalid input. Returning to sets menu.");
                } else {
                    System.out.println("Enter the place the set will be stored during production.");
                    System.out.println("If you don't know, type 'unknown'.");
                    String placeStored = IO.readln().trim();
                    if (!BasicSession.isValidTextInput(placeStored)) {
                        System.out.println("Invalid input. Returning to sets menu.");
                        continue;
                    } else if (placeStored.toLowerCase().equals("unknown")) {
                        placeStored = "(Storage Unknown)";
                    }
                    System.out.println("\nEnter a number to choose the size of the set.");
                    System.out.println("1. Extra Small");
                    System.out.println("2. Small");
                    System.out.println("3. Medium");
                    System.out.println("4. Large");
                    System.out.println("5. Extra Large");
                    System.out.println("6. Unsure");
                    String size = IO.readln().trim();
                    switch (size) {
                        case "1":
                            size = "Extra Small";
                            working.addSet(new Set(name, size, placeStored));
                            break;
                        case "2":
                            size = "Small";
                            working.addSet(new Set(name, size, placeStored));
                            break;
                        case "3":
                            size = "Medium";
                            working.addSet(new Set(name, size, placeStored));
                            break;
                        case "4":
                            size = "Large";
                            working.addSet(new Set(name, size, placeStored));
                            break;
                        case "5":
                            size = "Extra Large";
                            working.addSet(new Set(name, size, placeStored));
                            break;
                        case "6":
                            size = "Medium";
                            working.addSet(new Set(name, size, placeStored));
                            break;
                        default:
                            System.out.println("Invalid input. Returning to sets menu.");
                            break;
                    }
                }
            } else if (answer.equals("4")) {
                if (working.setsIsEmpty()) {
                    System.out.println("There are no sets to remove.");
                } else {
                    System.out.println("Select a set to remove.");
                    working.printSetsSimple();
                    String toRemove = IO.readln().trim();
                    if (!(BasicSession.isOption(toRemove, working.getSetsSize()))) {
                        System.out.println("Invalid input. Returning to sets menu.");
                    } else {
                        String removed = working.getSet(Integer.parseInt(toRemove) - 1).getName();
                        working.removeSet(Integer.parseInt(toRemove) - 1);
                        System.out.println(removed + " removed.");
                    }
                }
            } else if (answer.equals("5")) {
                System.out.println("Choose a set to work with.");
                working.printSetsSimple();
                String setAnswer = IO.readln().trim();
                if (BasicSession.isOption(setAnswer, working.getSetsSize())) {
                    Set set = working.getSet(Integer.parseInt(setAnswer) - 1);
                    BasicSession.workWithSpecificSet(set, working);
                } else {
                    System.out.println("Invalid input. Returning to sets menu.");
                }
            } else if (answer.equals("6")) {
                System.out.println("Returning to the show.");
                return;
            } else {
                System.out.println("Invalid input. Please try again.");
            }
        }
    }

    private static void workWithSpecificSet(Set set, Show working) {
        while (true) {
            System.out.println("\nSelect an option:");
            System.out.println("1. See detailed information on set.");
            System.out.println("2. Update name.");
            System.out.println("3. Update description.");
            System.out.println("4. Update source. (Where set originally came from)");
            System.out.println("5. Update size.");
            System.out.println("6. Update place stored.");
            System.out.println("7. Add use.");
            System.out.println("8. Modify use");
            System.out.println("9. Remove use.");
            System.out.println("10. Add material.");
            System.out.println("11. Remove material.");
            System.out.println("12. Add note");
            System.out.println("13. Remove note");
            System.out.println("14. Return to sets menu.");
            String answer = IO.readln().trim();
            switch (answer) {
                case "1":
                    System.out.println(set.toStringDetailed());
                    break;
                case "2":
                    BasicSession.nameSpecificTheatreObject(set);
                    break;
                case "3":
                    BasicSession.describeSpecificTheatreObject(set);
                    break;
                case "4":
                    BasicSession.sourceSpecificTheatreObject(set);
                    break;
                case "5":
                    //  Updating size
                    System.out.println("\nEnter a number to choose the size of the set.");
                    System.out.println("1. Extra Small");
                    System.out.println("2. Small");
                    System.out.println("3. Medium");
                    System.out.println("4. Large");
                    System.out.println("5. Extra Large");
                    System.out.println("6. Unsure");
                    String size = IO.readln().trim();
                    switch (size) {
                        case "1":
                            size = "Extra Small";
                            set.setSize(size);
                            break;
                        case "2":
                            size = "Small";
                            set.setSize(size);
                            break;
                        case "3":
                            size = "Medium";
                            set.setSize(size);
                            break;
                        case "4":
                            size = "Large";
                            set.setSize(size);
                            break;
                        case "5":
                            size = "Extra Large";
                            set.setSize(size);
                            break;
                        case "6":
                            size = "Medium";
                            set.setSize(size);
                            break;
                        default:
                            System.out.println("Invalid input. Returning to set menu.");
                            break;
                    }
                case "6":
                    // Updating place stored
                    System.out.println("Enter the place the set is stored during prodution.");
                    String placeStored = IO.readln().trim();
                    if (BasicSession.isValidTextInput(placeStored)) {
                        set.setSource(placeStored);
                        System.out.println("Storage place updated.");
                    } else {
                        System.out.println("Invalid input. Returning to set menu.");
                    }
                    break;
                case "7":
                    BasicSession.addUseSpecificTheatreObject(set, working);
                    break;
                case "8":
                    BasicSession.modifyUseSpecificTheatreObject(set, working);
                    break;
                case "9":
                    BasicSession.removeUseSpecificTheatreObject(set);
                    break;
                case "10":
                    BasicSession.addMaterialSpecificTheatreObject(set);
                    break;
                case "11":
                    BasicSession.removeMaterialSpecificTheatreObject(set);
                    break;
                case "12":
                    BasicSession.addNoteSpecificTheatreObject(set);
                    break;
                case "13":
                    BasicSession.removeNoteSpecificTheatreObject(set);
                    break;
                case "14":
                    System.out.println("Returning to sets menu.");
                    return;
                default:
                    System.out.println("Invalid input. Please try again.");
                    break;
            }
        }
    }

    private static void saveToAFile() {
        System.out.println("Please name the text file you would like to save to.");
        System.out.println("You can also type 'cancel' to cancel.");
        String fileName = IO.readln().trim();
        if (fileName.toLowerCase().equals("cancel")) {
            System.out.println("Cancelling operation.");
        } else if (fileName.indexOf(".txt") != fileName.length() - 4) {
            System.out.println("Invalid input. Please try again.");
        } else {
            try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
                oos.writeObject(shows);
            } catch (Exception e) {
                System.out.println("There was an error writing to the file. Returning to main menu.");
                e.printStackTrace();
                return;
            }
        }
    }

    private static void importFromFile() {
        System.out.println("\nChoose an option:");
        System.out.println("1. Add shows stored in file to current list.");
        System.out.println("2. Replace current list with shows in files.");
        System.out.println("3. Cancel and return to the main menu.");
        String answer = IO.readln().trim();
        if (answer.equals("1") || answer.equals("2")) {
            ArrayList<Show> tempShows = new ArrayList<Show>();
            System.out.println("Please name the text file you would like to save to.");
            System.out.println("You can also type 'cancel' to cancel.");
            String fileName = IO.readln().trim();
            if (fileName.toLowerCase().equals("cancel")) {
                System.out.println("Cancelling operation. Returning to main menu.");
                return;
            } else if (fileName.indexOf(".txt") != fileName.length() - 4) {
                System.out.println("Invalid input. Please try again.");
            }
            System.out.println("Attempting to import shows...");
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName))) {
                tempShows = (ArrayList<Show>) ois.readObject();
                ois.readObject();
            } catch (ClassNotFoundException e) {
                System.out.println("There was an error importing the shows. Returning to main menu.");
            } catch (EOFException e) {
                if (answer.equals("1")) {
                    shows.addAll(tempShows);
                } else {
                    shows = tempShows;
                }
                System.out.println("Shows successfully imported.");
            } catch (IOException e) {
                System.out.println("There was an error importing the shows. Returning to main menu.");
            }
        } else if (answer.equals("3")) {
            System.out.println("Returning to main menu.");
        } else {
            System.out.println("Invalid input. Returning to main menu.");
        }
    }

    /*
    * Checks to see if the input string temp is a number or not.
    * The filter string allows the program to check if it's a double, string, or none.
    */
    private static boolean isANumber(String temp, String filter) {
        try {
            if (!filter.equals("double")) {
                Integer.parseInt(temp);
                return true;
            }
        } catch (NumberFormatException e) {
            if (filter.equals("int")) {
                return false;
            }
        }
        try {
            Double.parseDouble(temp);
            return true;
        } catch (NumberFormatException e) {
        }
        return false;
    }

    /*
     * Checks to see if the input string is an option suitable for a menu.
     * The int highest is the highest number the menu has.
     * If the entered number is not an int from 1 to highest, the user failed to enter a valid option.
     */
    private static boolean isOption(String string, int highest) {
        if (BasicSession.isANumber(string, "int")) {
            int num = Integer.parseInt(string);
            if (num > 0 && num <= highest) {
                return true;
            }
        }
        return false;
    }

    /*
     * Checks to see if the input string is a valid text input.
     * A valid text input is defined by not being "" or a number.
     */
    private static boolean isValidTextInput(String string) {
        if (string.equals("") || BasicSession.isANumber(string, "none")) {
            return false;
        } else {
            return true;
        }
    }
}