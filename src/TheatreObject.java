import java.util.ArrayList;

public interface TheatreObject {
    String getName();
    String getDescription();
    String getSource();
    ArrayList<Use> getUses();
    ArrayList<String> getMaterials();
    ArrayList<String> getNotes();
    void setName(String name);
    void setDescription(String description);
    void setSource(String source);
    void addMaterial(String name);
    void addMaterial(int index, String name);
    void addNote(String note);
    void addNote(int index, String note);
    void addUse(Use use);
    void addUse(int index, Use use);
    void addUse(String actor, String scene);
    void addUse(int index, String actor, String scene);
    void addUse(String actor, String scene, String personIn, String personOut);
    void addUse(int index, String actor, String scene, String personIn, String personOut);
    String removeMaterial(int index);
    String removeNote(int index);
    Use removeUse(int index);
    boolean moveMaterial(int start, int end);
    boolean setMaterial(int index, String material);
    boolean moveNote(int start, int end);
    boolean setNote(int index, String note);
    boolean moveUse(int start, int end);
    boolean setUse(int index, Use use);
}
