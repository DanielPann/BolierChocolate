public class Main {
    public static void main(String[] args) {
        Boiler boiler = Boiler.getInstance();
        boiler.fill();
        boiler.mixer();
        boiler.drain();

        System.out.println("Is boiler empty? " + boiler.isEmpty());

        System.out.println("Is boiler heating? " + boiler.isHeating());
        
    }
}
