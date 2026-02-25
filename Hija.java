//Clase
public class Hija extends Padre{
    //Atributos
    protected String cilindrada;
    //Constructor
    public Hija(String marca,String modelo,int velocidadMaxima,String cilindrada){
        super(marca,modelo,velocidadMaxima);
        this.cilindrada=cilindrada;

    }

@Override
 public void mostrarInformacion(){
        System.out.println("Marca: "+this.marca);
        System.out.println("Modelo: "+this.modelo);
        System.out.println("Velocidad Maxima: "+this.velocidadMaxima);
        System.out.println("Cilindrada: "+this.cilindrada);

    }

    
}
