public class Auto {

    private Person[] insassen;
    private String name;
    public static final int HOECHSTGESCHWINDIGKEIT = 250;
    public static final int MAX_INSASSEN = 5;

    public Auto(int maxInsassen, String name) {
        if (maxInsassen < 1 || maxInsassen > MAX_INSASSEN) {
            throw new IllegalArgumentException("maxInsassen muss zwischen 1 und " + MAX_INSASSEN + " liegen.");
        }
        this.name = name;
        this.insassen = new Person[maxInsassen];
    }

    public boolean addInsasse(Person p) {
        for (int i = 0; i < insassen.length; i++) {
            if (insassen[i] == null) {
                insassen[i] = p;
                return true;
            }
        }
        return false;
    }

    public boolean removeInsasse(Person p) {
        for (int i = 0; i < insassen.length; i++) {
            if (insassen[i] != null && insassen[i].getName().equals(p.getName())) {
                insassen[i] = null;
                return true;
            }
        }
        return false;
    }

    public int getInsassenAnzahl() {
        int count = 0;
        for (Person p : insassen) {
            if (p != null) count++;
        }
        return count;
    }

    public void printInsassen() {
        System.out.println("Auto " + name + " hat " + getInsassenAnzahl() + " Insassen:");
        for (Person p : insassen) {
            if (p != null) {
                System.out.println(" - " + p.getName() + (p.getIstFahrer() ? " (Fahrer)" : ""));
            }
        }
    }

    public boolean hasFahrer() {
        for (Person p : insassen) {
            if (p != null && p.getIstFahrer()) {
                return true;
            }
        }
        return false;
    }

    public void fahrerWechseln(Person a) {
        if (a == null) {
            System.out.println("Keine Person angegeben.");
            return;
        }

        boolean imAuto = false;
        for (Person p : insassen) {
            if (p != null && p.getName().equals(a.getName())) {
                imAuto = true;
                break;
            }
        }
        if (!imAuto) {
            System.out.println(a.getName() + " ist nicht im Auto.");
            return;
        }

        // Setze aktuellen Fahrer (falls vorhanden) auf Beifahrer.
        for (Person p : insassen) {
            if (p != null && p.getIstFahrer()) {
                p.setIstFahrer(false);
                System.out.println(p.getName() + " ist jetzt Beifahrer.");
            }
        }
        a.setIstFahrer(true);
        System.out.println(a.getName() + " ist jetzt Fahrer.");
    }

    public void fahren(int streckeMeter) {
        if (!hasFahrer()) {
            System.out.println("Kein Fahrer im Auto! Kann nicht fahren.");
            return;
        }
        if (streckeMeter < 0) {
            System.out.println("Man kann keine negativen Meter fahren!");
            return;
        }
        if (streckeMeter > 10000) {
            System.out.println("Höchstens 10.000 Meter am Stück fahren!");
            return;
        }
        System.out.println("Das Auto " + name + " fährt " + streckeMeter + " Meter.");
    }
}
