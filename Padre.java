//clase
public class Padre {
    //Atributos
    protected String marca;
    protected String modelo;
    protected int velocidadMaxima;
    
    //Constructor 
    public Padre(String marca,String modelo, int velocidadMaxima){
        this.marca=marca;
        this.modelo=modelo;
        this.velocidadMaxima=velocidadMaxima;
    }
    //Metodo
    public void mostrarInformacion(){
        System.out.println("Marca: "+this.marca);
        System.out.println("Modelo: "+this.modelo);
        System.out.println("Velocidad Maxima: "+this.velocidadMaxima);

    }


    
}
