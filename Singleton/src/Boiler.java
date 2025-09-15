public class Boiler {
    private boolean isEmpty;
    private boolean isHeating;
    private static Boiler instance;
    
    private Boiler() {
        isEmpty = true;
        isHeating = false;
    }

    public static Boiler getInstance() {
        if (instance == null) {
            instance = new Boiler();
        }
        return instance;
    }

    public void fill() {
        if (isEmpty==true) {
            isEmpty = false;
            isHeating = false;
            System.out.println("Boiler filled.");
        } else {
            System.out.println("Boiler is already filled.");
        }
    }

    public void mixer() {
        if (isEmpty==false && isHeating==false) {
            isEmpty = false;
            isHeating = true;
            System.out.println("Boiler mixed.");
        }
    } 

    public void drain() {
        if (isEmpty==false && isHeating==true) {
            isEmpty = true;
            isHeating = false;
            System.out.println("Boiler drained.");
        } else {
            System.out.println("Boiler is already empty.");
        }
    }

    public boolean isEmpty() {
        return isEmpty;
    }

    public boolean isHeating() {
        return isHeating;
    }  
}
