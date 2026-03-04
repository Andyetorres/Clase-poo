
//Tenemos una clase que se llama Coche (super clase)
public class CocheElectrico extends Coche{
    private int capacidadBateria; //Nueva propiedad de coche electrico

    public CocheElectrico(String marca,int modelo,String color, String numeroPuertas,
         int cilindraje,double velocidadActual, int capacidadBateria){
        super(marca,modelo,color,numeroPuertas,cilindraje,velocidadActual);
        this.capacidadBateria = capacidadBateria;
    }
    
    public void cargarBateria(){
        System.out.println("Cargando la bateria de: "+this.getMarca()+" "+this.getModelo()+" "+this.getColor());
    }

    //vamos a sobre escribir un metodo
    //vamos a sobre escribir un metodo del padre
    //palabra clase @Override, nos indica que se sobre escribe un metodo
    @Override //bueda practica usarlo
    public void acelerar (double incremento){
        super.acelerar(incremento); //voy a llamar al metodo acelerar de mi padre o superClase
        System.out.println("El coche electrico usa energia de la bateria");
    }
}
