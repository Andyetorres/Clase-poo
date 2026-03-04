public class Coche {

    //propiedades privadas para el encapsulamiento
    private String color;
    private String marca;
    private int modelo;
    private String numeroPuertas;
    private int cilindraje;
    private double velocidadActual;

    public void arranca(){
        System.out.println("Coche arrancando");
    }

    //constructor para inicializar el objeto
    public Coche(String marca, int modelo, String color,String numeroPuertas,int cilindraje,double velocidadActual){
        this.marca = marca;
        this.modelo = modelo;
        this.cilindraje = cilindraje;
        this.velocidadActual = velocidadActual;
        this.numeroPuertas = numeroPuertas;
        this.color = color;
        
    }

    //Metodo publico para (GETTER y SETTER) para acceder y modificar las propiedades
    public String getMarca(){
        return marca;
    }

    public int getModelo(){
        return modelo;
    }

    public String getColor(){
        return color;
    }

    public String getNumeroPuertas (){
        return numeroPuertas;
    }

    public int getCilindraje() {
        return cilindraje;
    }

    public double getVelocidadActual() {
        return velocidadActual;
    }
    
    //Metodo para modificar la velocidad con la variable setter
    public void acelerar(double incremento){
        if (incremento > 0){
            this.velocidadActual += incremento;
            System.out.println("El coche esta acelerando >>> velocidad actual: "+ this.velocidadActual+ "km/h");
        }else{
            System.out.println("El incremento debe ser un valor positivo");
        }
    }
    
}
