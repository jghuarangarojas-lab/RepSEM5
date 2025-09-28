
package FIGURAS;

public class Circulo extends Figura {
   private String Nombre ;
   @Override
   public void setNombre(String nombre){
       this.Nombre = "Círculo";
   }
   @Override
   public String getNombre(){
       return "Círculo";
   }
    public Circulo(){
    }
    
    public Circulo(double Radio){
        super(Radio);
    }
    
    @Override
    public double CalcularArea() {
        return Math.PI * Math.pow(getRadio(), 2);
    }
    @Override
    public double CalculoLongitud(){
        return Math.PI *(2*getRadio());
    }
    @Override
    public double CalcularVolumen(){
       return 0;
    }
}
