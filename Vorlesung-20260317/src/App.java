public class App {
    public static void main(String[] args) throws Exception {
        Auto bmwAuto = new Auto(5, "BMW");
        Person anna = new Person("Anna", true);
        bmwAuto.addInsasse(anna);
        bmwAuto.addInsasse(new Person("Ben", false));
        bmwAuto.printInsassen();
        bmwAuto.fahrerWechseln(anna);
        bmwAuto.printInsassen();
        bmwAuto.fahren(200);

        Auto audiAuto = new Auto(4, "Audi");
        audiAuto.addInsasse(new Person("Clara", true));
        audiAuto.printInsassen();
        audiAuto.fahren(12000);
    }
}
