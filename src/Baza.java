import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Sorts;
import com.mongodb.client.model.Updates;
import org.bson.Document;

import java.util.ArrayList;
import java.util.List;

public class Baza {
    private final MongoCollection<Document> kolekcija;

    public Baza(){
        MongoClient klijent=MongoClients.create("mongodb://localhost:27017");
        MongoDatabase baza=klijent.getDatabase("pawpal");
        kolekcija=baza.getCollection("psi");
        pocetniPodaci();
    }
    //AKO JE BAZA PRAZNA DODAJE OVE DEFAULT CUKE
    private void pocetniPodaci(){
        if (kolekcija.countDocuments()==0){
            dodaj(new Pas(1,"Rex",3,"Mjesanac","U sklonistu","Srednji"));
            dodaj(new Pas(2,"Luna",2,"Labrador","U sklonistu","Veliki"));
            dodaj(new Pas(3,"Boris",7,"Mjesanac","U sklonistu","Srednji"));
            dodaj(new Pas(4,"Zara",1,"Husky","U sklonistu","Veliki"));
        }
    }
    //UPIS
    public void dodaj(Pas pas){
        Document d=new Document("id",pas.getId()).append("ime",pas.getIme())
                .append("dob",pas.getDob()).append("pasmina",pas.getPasmina())
                .append("status",pas.getStatus()).append("velicina",pas.getVelicina());
        kolekcija.insertOne(d);
    }

    //PRIKAZ SVIH
    public List<Pas> sviPsi(){
        List<Pas> lista=new ArrayList<>();
        for (Document d:kolekcija.find().sort(Sorts.ascending("id"))){
            lista.add(new Pas(
                    d.getInteger("id"),d.getString("ime"),d.getInteger("dob"),
                    d.getString("pasmina"),d.getString("status"),d.getString("velicina")));
        }
        return lista;
    }

    //AZURIRANJE
    public void edit(Pas pas){
        kolekcija.updateOne(
                Filters.eq("id",pas.getId()),
                Updates.combine(
                        Updates.set("ime",pas.getIme()),Updates.set("dob",pas.getDob()),Updates.set("pasmina",pas.getPasmina()),
                        Updates.set("status",pas.getStatus()),Updates.set("velicina",pas.getVelicina())));
    }

    //BRISANJE
    public void obrisi(int id){
        kolekcija.deleteOne(Filters.eq("id",id));
    }

    //UDOMLJAVANJE
    public void udomi(int id){
        kolekcija.updateOne(Filters.eq("id",id),Updates.set("status","Udomljen"));
    }

    //SLOBODAN ID
    public int sljedeciID(){
        Document zadnji=kolekcija.find().sort(Sorts.descending("id")).first();
        return zadnji==null ? 1 : zadnji.getInteger("id")+1;
    }

    //BROJANJE ZA EKSPORT
    public long ukupno(){
        return kolekcija.countDocuments();
    }

    public long brojStatus(String status){
        return kolekcija.countDocuments(Filters.eq("status",status));
    }

    public long brojVelicina(String velicina){
        return kolekcija.countDocuments(Filters.eq("velicina",velicina));
    }
}
