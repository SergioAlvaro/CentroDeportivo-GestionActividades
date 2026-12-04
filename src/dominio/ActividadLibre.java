import java.util.Scanner;
import java.util.Arraylist;

public class ActividadLibre () {
    Double PrecioBase (Scanner teclado){
        return teclado.nextDouble();
    }
    Double Descuento (Scanner teclado){
        return teclado.nextDouble();
    }
    Double libre (Double Descuento, Double PrecioBase){
        if((PrecioBase - Descuento) => 0){
            return PrecioBase-Descuento;
        }else{
            return 0;
        }
    }
}