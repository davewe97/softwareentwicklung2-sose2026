public class Person {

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