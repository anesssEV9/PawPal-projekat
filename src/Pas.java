public class Pas {
    private static int sljedeciID=1;

    public int id;
    public String ime;
    public int dob;
    public String pasmina;
    public String status;
    public String velicina;

    //KONSTRUKTOR BEZ ID-A, AUTOMATSKI SE DODJELJUJE
    public Pas(String ime, int dob, String pasmina, String status, String velicina){
        this(sljedeciID++,ime,dob,pasmina,status,velicina);
    }

    //DEFAULT
    public Pas(int id, String ime, int dob, String pasmina, String status, String velicina) {
        this.id=id;
        this.ime=ime;
        this.dob=dob;
        this.pasmina=pasmina;
        this.status=status;
        this.velicina=velicina;
    }

    public static void setSljedeciID(int id) {
        sljedeciID = id;
    }

    //GETTERI
    public int getId(){ return id; }
    public String getIme(){ return ime; }
    public int getDob(){ return dob; }
    public String getPasmina(){ return pasmina; }
    public String getVelicina(){ return velicina; }
    public String getStatus(){ return status; }
}
