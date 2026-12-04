import java.util.Scanner;
import java.util.Arraylist;

public class ActividadDirigida () {
    Double PrecioBase (Scanner teclado){
        return teclado.nextDouble();
    }
    Double SuplementoMonitor (Scanner teclado){
        return teclado.nextDouble();
    }
    Double dirigida (Double SuplementoMonitor, Double PrecioBase){
        return PrecioBase + SuplementoMonitor;
    }


}