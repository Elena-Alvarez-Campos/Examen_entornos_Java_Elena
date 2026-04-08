import java.util.Scanner;

public class NaveCarguero extends NaveEspacial{
    //Atributo extra
    private double toneladasCarga;
    //constructor
    public NaveCarguero(String matricula,int tripulacion,int combustible, double toneladasCarga){
        super(matricula,tripulacion,combustible);
        this.toneladasCarga=toneladasCarga;
    }
    @Override
    public void realizarMision(){
        System.out.println("Transportando suministros a la colonia...");
    }
    //Metodo exclusivo de la nave carguero
    public void cargarSuministros(){
        System.out.println("Pulsa que tipo de carga se va a añadir\n"+
                "1.Cajas\n"+"2.Toneladas\n");
        Scanner scanOp =new Scanner(System.in);
        Scanner scanCaj = new Scanner(System.in);
        try {
            int opcion = scanOp.nextInt();
            switch (opcion){
                case 1:
                    System.out.println("¿Cuantas cajas se van a añadir?");
                    int cajas= scanCaj.nextInt();
                    System.out.println("Se han añadido "+cajas+" cajas");
                    break;
                case 2:
                    System.out.println("¿Cuantas toneladas se va a añadir?");
                    double ton=scanCaj.nextDouble();
                    System.out.println("Añade un texto desctriptivo sobre la carga");
                    Scanner scanTxt=new Scanner(System.in);
                    String txt=scanTxt.nextLine();
                    this.toneladasCarga+=ton;
                    System.out.println("Se han añadido "+ton+" toneladas\n"+"Descripción: "+txt);

                    break;
                default: System.out.println("Opción inválida");
            }
        }catch(Exception e){
            System.out.println("Opción incompatible, carga sin añadir");
        }
    }
}
