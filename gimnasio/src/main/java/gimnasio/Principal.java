package gimnasio;

import com.mongodb.client.*;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import org.bson.Document;
import org.bson.conversions.Bson;
import java.util.Arrays;

public class Principal {
    public static void main(String[] args) {
        
        // 1. CONEXIÓN (Pág. 51 del temario)
        try (MongoClient mongoClient = MongoClients.create("mongodb://localhost:27017")) {
            MongoDatabase database = mongoClient.getDatabase("Gimnasio");
            MongoCollection<Document> collection = database.getCollection("Socios");

            // Ejercicio 1
            
            Document socio1 = new Document("id_socio", "S001")
                    .append("nombre", "Pepe Pérez")
                    .append("edad", 25)
                    .append("cuota_pagada", false)
                    .append("contacto", new Document("telefono", "912344556").append("tipo", "fijo"))
                    .append("actividades", Arrays.asList("Yoga", "Pilates"));

            Document socio2 = new Document("id_socio", "S002")
                    .append("nombre", "Socio de Prueba")
                    .append("edad", 22)
                    .append("cuota_pagada", false)
                    .append("contacto", new Document("telefono", "600112233").append("tipo", "móvil"))
                    .append("actividades", Arrays.asList("Crossfit"))
                    .append("observaciones", "Campo extra para heterogeneidad");

            Document socio3 = new Document("id_socio", "S003")
                    .append("nombre", "Paco Sanz")
                    .append("edad", 75)
                    .append("cuota_pagada", true)
                    .append("contacto", new Document("telefono", "934455667").append("tipo", "fijo"))
                    .append("actividades", Arrays.asList("Yoga", "Natación"));

            Document socio4 = new Document("id_socio", "S004")
                    .append("nombre", "Lucía Pérez")
                    .append("edad", 28)
                    .append("cuota_pagada", true)
                    .append("contacto", new Document("telefono", "655443322").append("tipo", "móvil"))
                    .append("actividades", Arrays.asList("Pesas"));

            collection.insertMany(Arrays.asList(socio1, socio2, socio3, socio4));

            // Ejercicio 2
            
            System.out.println("Lista todos los socios");
            FindIterable<Document> todos = collection.find();
            for (Document doc : todos) {
                System.out.println(doc.toJson());
            }

            System.out.println("\n Socios cuota false y menos de 30");
            Bson filtroImpago = Filters.and(Filters.eq("cuota_pagada", false), Filters.lt("edad", 30));
            FindIterable<Document> impagos = collection.find(filtroImpago);
            for (Document doc : impagos) {
                System.out.println(doc.toJson());
            }

            System.out.println("\n Socios contacto tipo fijo");
            Bson filtroFijo = Filters.eq("contacto.tipo", "fijo");
            FindIterable<Document> fijos = collection.find(filtroFijo);
            for (Document doc : fijos) {
                System.out.println(doc.toJson());
            }

            // Ejercicio 3
            Bson filtroYoga = Filters.eq("actividades", "Yoga");
            Bson cambios = Updates.combine(
                    Updates.set("cuota_pagada", true),
                    Updates.set("descuento_fidelidad", 15)
            );
            collection.updateMany(filtroYoga, cambios);

            // Ejercicio 4
            collection.deleteMany(Filters.eq("nombre", "Socio de Prueba"));
            collection.deleteMany(Filters.gt("edad", 70));

           
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}