public class NaveCombate extends NaveEspacial implements MotorHiperespacial{
    //constructor
    public NaveCombate(String matricula,int tripulacion,int combustible){
        super(matricula,tripulacion,combustible);

    }
    @Override
    public void realizarMision(){
        System.out.println("Patrullando sector y armando escudos...");
    }
    @Override
    public void iniciarSaltoLuz(){
        System.out.println("Salto táctico evasivo iniciado");
    }
}
