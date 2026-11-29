import java.util.ArrayList;
import java.io.PrintWriter;
import java.io.IOException;
import java.io.FileOutputStream;
import java.io.Serializable;

public class Show implements Serializable {

    private String title;
    private int numScenes;
    private ArrayList<String> actors;
    private ArrayList<Prop> props;
    private ArrayList<Costume> costumes;
    private ArrayList<Set> sets;

    public Show(String title, int numScenes) {
        this.title = title;
        this.numScenes = numScenes;
        actors = new ArrayList<String>();
        props = new ArrayList<Prop>();
        costumes = new ArrayList<Costume>();
        sets = new ArrayList<Set>();
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title != null && !(title.equals(""))) {
            this.title = title;
        }
    }

    public int getNumScenes() {
        return numScenes;
    }

    public void setNumScenes(int numScenes) {
        if (numScenes > 0) {
            this.numScenes = numScenes;
        }
    }

    public void printActors() {
        System.out.println("Actors:");
        for (int i = 0; i < actors.size(); i++) {
            System.out.println("" + (i + 1) + ". " + actors.get(i));
        }
    }

    public int getActorsSize() {
        return actors.size();
    }

    public boolean actorsIsEmpty() {
        if (actors.size() == 0) {
            return true;
        }
        return false;
    }

    public void addActor(String actor) {
        actors.add(actor);
    }

    public boolean addActor(int index, String actor) {
        if (index < 0 || index > actors.size()) {
            return false;
        } else {
            actors.add(index, actor);
            return true;
        }
    }

    public String getActor(int index) {
        if (index < 0 || index > actors.size()) {
            return "";
        } else {
            return actors.get(index);
        }
    }

    public boolean removeActor(int index) {
        if (index < 0 || index > actors.size()) {
            return false;
        } else {
            actors.remove(index);
            return true;
        }
    }

    public void addProp(Prop prop) {
        props.add(prop);
    }

    public boolean addProp(int index, Prop prop) {
        if (index < 0 || index > props.size()) {
            return false;
        } else {
            props.add(index, prop);
            return true;
        }
    }

    public boolean propsIsEmpty() {
        if (props.size() == 0) {
            return true;
        }
        return false;
    }

    public void printPropsSimple() {
        System.out.println("Props:");
        for (int i = 0; i < props.size(); i++) {
            System.out.println((i + 1) + ". " + props.get(i).toString());
        }
    }

    public void printPropsDetailed() {
        System.out.println("Props:");
        for (int i = 0; i < props.size(); i++) {
            System.out.println((i + 1) + ". " + props.get(i).toStringDetailed());
        }
    }

    public int getPropsSize() {
        return props.size();
    }

    public Prop getProp(int index) {
        return props.get(index);
    }

    public boolean removeProp(int index) {
        if (index < 0 || index > props.size()) {
            return false;
        } else {
            props.remove(index);
            return true;
        }
    }

    public void addCostume(Costume costume) {
        costumes.add(costume);
    }

    public boolean addCostume(int index, Costume costume) {
        if (index < 0 || index > costumes.size()) {
            return false;
        } else {
            costumes.add(index, costume);
            return true;
        }
    }

    public boolean costumesIsEmpty() {
        if (costumes.size() == 0) {
            return true;
        }
        return false;
    }

    public void printCostumesSimple() {
        System.out.println("Costumes:");
        for (int i = 0; i < costumes.size(); i++) {
            System.out.println((i + 1) + ". " + costumes.get(i).toString());
        }
    }

    public void printCostumesDetailed() {
        System.out.println("Costumes:");
        for (int i = 0; i < costumes.size(); i++) {
            System.out.println((i + 1) + ". " + costumes.get(i).toStringDetailed());
        }
    }

    public int getCostumesSize() {
        return costumes.size();
    }

    public Costume getCostume(int index) {
        return costumes.get(index);
    }

    public boolean removeCostume(int index) {
        if (index < 0 || index > costumes.size()) {
            return false;
        } else {
            costumes.remove(index);
            return true;
        }
    }

    public void addSet(Set set) {
        sets.add(set);
    }

    public boolean addSet(int index, Set set) {
        if (index < 0 || index > sets.size()) {
            return false;
        } else {
            sets.add(index, set);
            return true;
        }
    }

    public boolean setsIsEmpty() {
        if (sets.size() == 0) {
            return true;
        }
        return false;
    }

    public void printSetsSimple() {
        System.out.println("Sets:");
        for (int i = 0; i < sets.size(); i++) {
            System.out.println((i + 1) + ". " + sets.get(i).toString());
        }
    }

    public void printSetsDetailed() {
        System.out.println("Sets:");
        for (int i = 0; i < sets.size(); i++) {
            System.out.println((i + 1) + ". " + sets.get(i).toStringDetailed());
        }
    }

    public int getSetsSize() {
        return sets.size();
    }

    public Set getSet(int index) {
        return sets.get(index);
    }

    public boolean removeSet(int index) {
        if (index < 0 || index > sets.size()) {
            return false;
        } else {
            sets.remove(index);
            return true;
        }
    }

    public void saveAsText(String fileName) throws IOException {
        PrintWriter pw = new PrintWriter(new FileOutputStream(fileName));
        pw.println(this.toString());
        pw.flush();
        pw.close();
    }

    @Override
    public String toString() {  //  Stores the entire show as a string
        String result = "";
        result += "Title: " + title + "\n" + "Number of Scenes: " + numScenes + "\n"
                + "Actors involved:  ";
        int lineBreak = 0;
        for (int i = 0; i < actors.size() - 1; i++) {
            result += actors.get(i) + ", ";
            if (lineBreak == 5) {
                result += "\n";
                lineBreak = 0;
            } else {
                lineBreak++;
            }
        }
        result += actors.get(actors.size() - 1) + "\n\n" + "Props:\n";
        for (int i = 0; i < props.size(); i++) {
            result += props.get(i) + "\n";
        }
        result += "\n" + "Costumes:\n";
        for (int i = 0; i < costumes.size(); i++) {
            result += costumes.get(i) + "\n";
        }
        result += "\n" + "Sets:\n";
        for (int i = 0; i < sets.size(); i++) {
            result += sets.get(i) + "\n";
        }
        return result;
    }
}