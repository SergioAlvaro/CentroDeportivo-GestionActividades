import src.dominio.ActividadDirigida;
import src.dominio.ActividadLibre;
import java.util.Scanner;

public class Actividad(){
    Scanner teclado = new Scanner(System.in);
    public String tipo (Scanner teclado);
    public Double CalcularPrecio (Double PrecioBase, Double Descuento, Double SuplementoMonitor){
        if (tipo.equals(ADir)){
            return (ActividadDirigida.SuplementoMonitor + ActividadDirigida.PrecioBase);
        }
        else{
           return (ActividadLibre.PrecioBase - ActividadLibre.Descuento);
        }
    }
    main.

}