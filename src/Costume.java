import java.util.ArrayList;
import java.io.Serializable;

public class Costume implements TheatreObject, Serializable {
    private String name;
    private String description;
    private String closet;  //  The closet the costume is stored in when not in use
    private String source;  //  Where the costume came from.
    private ArrayList<Use> uses;
    private ArrayList<String> materials;
    private ArrayList<String> notes;

    public Costume(String name, String closet) {
        this.name = name;
        description = "(No description)";
        this.closet = closet;
        source = null;
        uses = new ArrayList<Use>();
        materials = new ArrayList<String>();
        notes = new ArrayList<String>();
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        if (description == null) {
            return "No description entered";
        } else {
            return description;
        }
    }

    public String getCloset() {
        if (description == null) {
            return "No closet entered";
        } else {
            return closet;
        }
    }

    public String getSource() {
        if (description == null) {
            return "No source entered";
        } else {
            return source;
        }
    }

    public ArrayList<Use> getUses() {
        return uses;
    }

    public ArrayList<String> getMaterials() {
        return materials;
    }

    public ArrayList<String> getNotes() {
        return notes;
    }

    public void setName(String name) {
        if (name != null && !(name.equals(""))) {
            this.name = name;
        }
    }

    public void setDescription(String description) {
        if (description != null && !(description.equals(""))) {
            this.description = description;
        }
    }

    public void setCloset(String closet) {
        if (closet != null && !(closet.equals(""))) {
            this.closet = closet;
        }
    }

    public void setSource(String source) {
        if (source != null && !(source.equals(""))) {
            this.source = source;
        }
    }

    public void addMaterial(String name) {
        materials.add(name);
    }

    public boolean addMaterial(int index, String name) {
        if (index < 0 || index > materials.size()) {
            return false;
        } else {
            materials.add(index, name);
            return true;
        }
    }

    public boolean moveMaterial(int start, int end) {
        if (start >= materials.size() || end >= materials.size() || start < 0 || end < 0) {
            return false;
        } else if (start == end) {
            return false;
        } else if (start > end) {
            String temp = materials.get(start);
            materials.remove(start);
            materials.add(end, temp);
        } else {
            materials.add(end, materials.get(start));
            materials.remove(start);
        }
        return true;
    }

    public boolean setMaterial(int index, String material) {
        if (index >= materials.size() || index < 0) {
            return false;
        } else {
            materials.set(index, material);
            return true;
        }
    }

    public String getMaterial(int index) {
        if (index >= materials.size() || index < 0) {
            return null;
        } else {
            return materials.get(index);
        }
    }

    public String removeMaterial(int index) {
        if (index >= materials.size() || index < 0) {
            return null;
        } else {
            return materials.remove(index);
        }
    }

    public int getMaterialsSize() {
        return materials.size();
    }

    public void printMaterials() {
        for (int i = 0; i < materials.size(); i++) {
            System.out.println((1 + i) + ". " + materials.get(i));
        }
    }

    public void addNote(String note) {
        notes.add(note);
    }

    public boolean addNote(int index, String note) {
        if (index < 0 || index > notes.size()) {
            return false;
        } else {
            notes.add(index, note);
            return true;
        }
    }

    public boolean moveNote(int start, int end) {
        if (start >= notes.size() || end >= notes.size() || start < 0 || end < 0) {
            return false;
        } else if (start == end) {
            return false;
        } else if (start > end) {
            String temp = notes.get(start);
            notes.remove(start);
            notes.add(end, temp);
        } else {
            notes.add(end, notes.get(start));
            notes.remove(start);
        }
        return true;
    }

    public boolean setNote(int index, String material) {
        if (index >= notes.size() || index < 0) {
            return false;
        } else {
            notes.set(index, material);
            return true;
        }
    }

    public String getNote(int index) {
        if (index >= notes.size() || index < 0) {
            return null;
        } else {
            return notes.get(index);
        }
    }

    public String removeNote(int index) {
        if (index >= notes.size() || index < 0) {
            return null;
        } else {
            return notes.remove(index);
        }
    }

    public int getNotesSize() {
        return notes.size();
    }

    public void printNotes() {
        for (int i = 0; i < notes.size(); i++) {
            System.out.println((1 + i) + ". " + notes.get(i));
        }
    }

    public void addUse(Use use) {
        uses.add(use);
    }

    public boolean addUse(int index, Use use) {
        if (index < 0 || index > uses.size()) {
            return false;
        } else {
            uses.add(index, use);
            return true;
        }
    }

    public void addUse(String actor, int scene) {
        uses.add(new Use(actor, scene));
    }

    public boolean addUse(int index, String actor, int scene) {
        if (index < 0 || index > uses.size()) {
            return false;
        } else {
            uses.add(index, new Use(actor, scene));
            return true;
        }
    }

    public void addUse(String actor, int scene, String personIn, String personOut) {
        uses.add(new Use(actor, scene, personIn, personOut));
    }

    public boolean addUse(int index, String actor, int scene, String personIn, String personOut) {
        if (index < 0 || index > uses.size()) {
            return false;
        } else {
            uses.add(index, new Use(actor, scene, personIn, personOut));
            return true;
        }
    }

    public boolean moveUse(int start, int end) {
        if (start >= uses.size() || end >= uses.size() || start < 0 || end < 0) {
            return false;
        } else if (start == end) {
            return false;
        } else if (start > end) {
            Use temp = uses.get(start);
            uses.remove(start);
            uses.add(end, temp);
        } else {
            uses.add(end, uses.get(start));
            uses.remove(start);
        }
        return true;
    }

    public boolean setUse(int index, Use use) {
        if (index >= uses.size() || index < 0) {
            return false;
        } else {
            uses.set(index, use);
            return true;
        }
    }

    public Use getUse(int index) {
        if (index >= uses.size() || index < 0) {
            return null;
        } else {
            return uses.get(index);
        }
    }

    public Use removeUse(int index) {
        if (index >= uses.size() || index < 0) {
            return null;
        } else {
            return uses.remove(index);
        }
    }

    public int getUsesSize() {
        return uses.size();
    }

    public void printUses() {
        for (int i = 0; i < uses.size(); i++) {
            System.out.println((1 + i) + ". " + uses.get(i));
        }
    }

    @Override
    public String toString() {
        if (source == null) {
            return name + " - Closet: " + closet + " - " + description;
        } else {
            return name + " - Closet: " + closet + " - " + description + " - From: " + source + ".\n";
        }
    }

    public String toStringDetailed() {
        String result = "";
        if (source == null) {
            result += name + " - " + "Closet: " + closet + " - " + description + "\n";
        } else {
            result += name + " - Closet: " + closet + " - " + description + " - From: " + source + ".\n";
        }
        result += "Closet: " + closet + "\n";
        result += "Uses:\n";
        if (uses.isEmpty()) {
            result += "No uses.\n";
        } else {
            for (int i = 0; i < uses.size(); i++) {
                result += uses.get(i) + "\n";
            }
        }
        result += "Materials:\n";
        if (materials.isEmpty()) {
            result += "No materials.\n";
        } else {
            for (int i = 0; i < materials.size(); i++) {
                result += materials.get(i) + "\n";
            }
        }
        result += "Notes:\n";
        if (notes.isEmpty()) {
            result += "No notes.";
        } else {
            for (int i = 0; i < notes.size(); i++) {
                result += notes.get(i) + "\n";
            }
        }
        return result;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Costume)) {
            return false;
        } else {
            Costume c = (Costume) o;
            boolean usesEquals = true;
            if (this.uses.size() != c.uses.size()) {
                return false;
            } else {
                for (int i = 0; i < this.uses.size(); i++) {
                    if (!(this.uses.get(i).equals(c.uses.get(i)))) {
                        usesEquals = false;
                    }
                }
            }
            return this.name.equals(c.name) && usesEquals;
        }
    }
}