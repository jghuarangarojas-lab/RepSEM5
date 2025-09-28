
package FIGURAS;

public class Cilindro extends Figura{
   private int Altura;
   private String Nombre ;
   @Override
   public void setNombre(String nombre){
       this.Nombre = "Cilindro";
   }
   @Override
   public String getNombre(){
       return "Cilindro";
   }
    public Cilindro(){    
    }
   
    public Cilindro(int Altura, double Radio){
       super(Radio);
       this.Altura = Altura;
    }
    @Override
    public int getAltura() {
        return Altura;
    }
    @Override
    public void setAltura(int Altura) {
        this.Altura = Altura;
    }
   
    @Override
    public double CalcularArea(){
       Circulo c = new Circulo(getRadio());
       return 2*c.CalcularArea()+(getRadio()*2*Math.PI*getAltura());
    }
    @Override
    public double CalculoLongitud(){
        return Math.PI *(2*getRadio()*getAltura());
    }
    @Override
    public double CalcularVolumen(){
       Circulo c = new Circulo(getRadio());
       return c.CalcularArea()*getAltura();
    }
}
