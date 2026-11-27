import java.util.ArrayList;

public class Show {

    private String title;
    private int numScenes;
    private ArrayList<String> actors;
    private ArrayList<Prop> props;
    private ArrayList<Costume> costumes;

    public Show(String title, int numScenes) {
        this.title = title;
        this.numScenes = numScenes;
        actors = new ArrayList<String>();
        props = new ArrayList<Prop>();
        costumes = new ArrayList<Costume>();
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

    @Override
    public String toString() {  //  Stores the entire show as a string
        String result = "";
        result += "Title: " + title + "\n" + "Number of Scenes: " + numScenes + "\n"
                + "Actors involved:";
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
        result += actors.get(actors.size() - 1) + "\n\n" + "Props:";
        for (int i = 0; i < props.size(); i++) {
            result += props.get(i) + "\n";
        }
        result += "\n" + "Costumes:";
        for (int i = 0; i < costumes.size(); i++) {
            result += costumes.get(i) + "\n";
        }
        return result;
    }
}