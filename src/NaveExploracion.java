public class NaveExploracion extends NaveEspacial implements MotorHiperespacial{
    //constructor
    public NaveExploracion(String matricula,int tripulacion,int combustible){
        super(matricula,tripulacion,combustible);

    }
    @Override
    public void realizarMision(){
        System.out.println("Escaneando planetas desconocidos...");
    }
    @Override
    public void iniciarSaltoLuz(){
        System.out.println("Activando hipervisor. Saltando a coordenadas seguras");
    }
}
