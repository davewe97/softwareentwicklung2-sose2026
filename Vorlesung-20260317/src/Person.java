public class Person {
    private String name;

    // Copy Konstruktor
    public Person(Person p) {
        this.name = p.name;
    }

    public Person(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    private final String name;
    private boolean istFahrer;

    public Person(String name, boolean istFahrer) {
        this.name = name;
        this.istFahrer = istFahrer;
    }

public void setIstFahrer(boolean istFahrer) {
    this.istFahrer = istFahrer;
}   

    public String getName() {
        return name;
    }

    public boolean getIstFahrer() {
        return istFahrer;
    }


}