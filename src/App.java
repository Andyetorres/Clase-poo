public class App {
    public static void main(String[] args) throws Exception {
       
        //Creando un objeto
        //Coche coche1 = new Coche("Lambo", 2027, "negro con rojo", "2", 1500, 150.0);
        CocheElectrico cocheElectrico1 = new CocheElectrico("Tesla", 2027, "Negro con rojo",
                                                             "4", 1500, 100.0, 200);
        
        //Acceder a las propiedades con los metodos
        /*System.out.println("Mi coche es un: " +coche1.getMarca()+" "+coche1.getModelo()+
                            " "+coche1.getColor()+" de cilindraje "+coche1.getCilindraje()+" y con "+coche1.getNumeroPuertas()+" puetas");

        coche1.acelerar(100);*/

        System.out.println("Mi coche electrico es un: "+cocheElectrico1.getMarca()+" "+cocheElectrico1.getModelo());

        //Metodo de la clase padre
        cocheElectrico1.acelerar(60);

        //Metodo de clase hija
        cocheElectrico1.cargarBateria();
    }

}
