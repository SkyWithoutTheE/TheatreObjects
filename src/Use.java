public class Use {

    private String actor;
    private String scene;
    private String personIn;
    private String personOut;

    public Use(String actor, String scene, String personIn, String personOut) {
        this.actor = actor;
        this.scene = scene;
        this.personIn = personIn;
        this.personOut = personOut;
    }

    public Use(String actor, String scene) {
        this.actor = actor;
        this.scene = scene;
        personIn = null;
        personOut = null;
    }

    public String getActor() {
        return actor;
    }

    public String getScene() {
        return scene;
    }

    public String getPersonIn() {
        return personIn;
    }

    public String getPersonOut() {
        return personOut;
    }

    public void setActor(String actor) {
        this.actor = actor;
    }

    public void setScene(String scene) {
        this.scene = scene;
    }

    public void setPersonIn(String personIn) {
        this.personIn = personIn;
    }

    public void setPersonOut(String personOut) {
        this.personOut = personOut;
    }

    @Override
    public String toString() {
        return actor + " " + scene;
    }

    public boolean Equals(Object o) {
        if (!(o instanceof Use)) {
            return false;
        } else {
            Use u = (Use) o;
            return this.actor.equals(u.actor) && this.scene.equals(u.scene)
                    && this.personIn.equals(u.personIn) && this.personOut.equals(u.personOut);
        }
    }

    //@Override?
    public String[] toArray() {
        return new String[]{actor, scene, personIn, personOut};
    }
}
