package non_static_inner_class;

class Car {
    private String name;
    private String model;
    private Engine engine;

    protected Car(String name, String model, int horsePower) {
        this.name = name;
        this.model = model;
        this.engine = new Engine(horsePower);
    }

    private class Engine {
        private int horsePower;

        protected Engine(int horsePower) {
            this.horsePower = horsePower;
        }

        void engineStart() {
            System.out.println("🚗 Your " + name + " " + model + " is starting...");
            System.out.println("✨ Engine Started successfully with " + horsePower + " Horsepower! Enjoy the ride! 🌟");
        }

        void engineOff() {
            System.out.println("🔑 Engine of " + name + " " + model + " is turned off. Have a great day! 😊");
        }
    }

    void carStart() {
        System.out.println("Car is ready to start...");
        this.engine.engineStart();
    }

    void carStop() {
        System.out.println("Car is preparing to stop...");
        this.engine.engineOff();
    }
}

public class VehicleSystem {
    public static void main(String[] args) {
        Car car = new Car("Swift", "Dzire", 1240);
        car.carStart();
        car.carStop();
    }
}
