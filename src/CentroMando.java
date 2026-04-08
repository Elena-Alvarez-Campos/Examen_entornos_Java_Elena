import java.util.ArrayList;

public class CentroMando {
    public static void main(String[] args) {
        ArrayList<NaveEspacial> lista=new ArrayList<NaveEspacial>();
        ArrayList<MotorHiperespacial> listaIntergalacticos=new ArrayList<MotorHiperespacial>();

        NaveExploracion Nav1=new NaveExploracion("123456A",100,80);
        NaveExploracion Nav2=new NaveExploracion("111111A",900,90);
        NaveCombate Nav3=new NaveCombate("987654B",50,40);
        NaveCombate Nav4=new NaveCombate("222222B",60,50);
        NaveCarguero Nav5=new NaveCarguero("654321C",40,80,30);
        NaveCarguero Nav6=new NaveCarguero("333333C",70,70,50);
        /* //Prueba de la carga de suministros
        Nav6.cargarSuministros();
        */
        //Se añaden todas las naves a la lista normal
        lista.add(Nav1);lista.add(Nav2);lista.add(Nav3);
        lista.add(Nav4);lista.add(Nav5);lista.add(Nav6);
        //Se añaden solo las naves que posúen un Motor Hiperespacial
        listaIntergalacticos.add(Nav1);listaIntergalacticos.add(Nav2);listaIntergalacticos.add(Nav3);listaIntergalacticos.add(Nav4);

        //Todos realizan sus misiones
        System.out.println("Realizar Misión");
        for(int i=0;i<lista.size();i++){
            lista.get(i).realizarMision();
        }
        System.out.println("Misiones realizadas");

        //Solo las que tienen la tecnología harán salto luz
        System.out.println("Saltos luz");
        for(int i=0;i<listaIntergalacticos.size();i++){
            listaIntergalacticos.get(i).iniciarSaltoLuz();
        }
        System.out.println("Fin de saltos luz");
    }
}
