import java.util.Scanner;

public class CarsAssemble {
    double cantidad_coches = 221;
    double porcentaje_perdida;

    public double porcentaje_perdida(int speed) {
        if (speed >= 1 && speed <= 4 ) {
            porcentaje_perdida =0.10;
        } else if (speed >= 5 && speed <= 8 ) {
            porcentaje_perdida =0.9;
        } else if (speed == 9) {
            porcentaje_perdida =0.8;
        } else if (speed == 10) {
            porcentaje_perdida =0.77;
        }
        return speed * porcentaje_perdida * cantidad_coches;
    }

    public double productionRatePerHour(int speed) {
        return porcentaje_perdida(speed);
    }

    public int workingItemsPerMinute(int speed) {
        return (int) porcentaje_perdida(speed)/60;
    }
    public void main(String[] args) {
        System.out.println(productionRatePerHour(workingItemsPerMinute(8)));
    }
}
