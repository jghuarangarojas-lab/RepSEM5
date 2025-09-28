
package FIGURAS;

public class Figura {
    private String Nombre;
    private double Radio;
    private int Altura;
    public Figura(){
    }

    public Figura(double Radio) {
        this.Radio = Radio;
    }

    public double getRadio() {
        return Radio;
    }

    public void setRadio(double Radio) {
        this.Radio = Radio;
    }

    public String getNombre() {
        return Nombre;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public int getAltura() {
        return Altura;
    }

    public void setAltura(int Altura) {
        this.Altura = Altura;
    }
    
    public double CalcularArea() {
        return 0.0;
    }
    public double CalcularVolumen() {
        return 0.0;
    }
    public double CalculoLongitud() {
        return 0.0;
    }
}
