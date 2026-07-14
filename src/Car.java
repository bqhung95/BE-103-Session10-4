public class Car {
    int currentSpeed = 0;

    void accelerate(){
         currentSpeed +=10;
        System.out.println("Car accelerates by default : +10 km/h");
    }

    void accelerate(int speed){
        System.out.println("Car accelerates by " + speed + "km/h");
        currentSpeed+=speed;
    }
    void accelerate(int speed, int seconds){
        int increase = 0;
        increase= speed * seconds;
        currentSpeed+=increase;
        System.out.println("Car accelerates " + increase + "km/h ( speed * time)");
    }

    void printStatus(){
        System.out.println("Current speed: " + currentSpeed + " km/h" );
    }
}
