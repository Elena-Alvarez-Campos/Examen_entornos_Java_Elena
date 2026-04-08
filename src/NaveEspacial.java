public abstract class NaveEspacial {
    //Atributos
    private String matricula;
    private int tripulacion;
    private int combustible;
    //constructor
    public NaveEspacial(String matricula,int tripulacion,int combustible){
        this.matricula=matricula;
        this.tripulacion=tripulacion;
        this.combustible=combustible;
    }
    //Getters y setters
    public void setCombustible(int combustible) {
        this.combustible = combustible;
    }
    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }
    public void setTripulacion(int tripulacion) {
        this.tripulacion = tripulacion;
    }
    public int getCombustible() {
        return combustible;
    }
    public String getMatricula() {
        return matricula;
    }
    public int getTripulacion() {
        return tripulacion;
    }
    //Métodos
    public abstract void realizarMision();
}
