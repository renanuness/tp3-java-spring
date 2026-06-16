package com.renan.tp3;

import com.mongodb.*;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.bson.Document;

@SpringBootApplication
public class Tp3Application {
	public static void main(String[] args) throws Exception {
		SpringApplication.run(Tp3Application.class, args);
	}

	public static void configureMongo(){
		String connectionString = "mongodb+srv://renan_db_user:XMDuThaFHurSfjBm@testemongo.dkxwni2.mongodb.net/?appName=testemongo";
		ServerApi serverApi = ServerApi.builder()
				.version(ServerApiVersion.V1)
				.build();
		MongoClientSettings settings = MongoClientSettings.builder()
				.applyConnectionString(new ConnectionString(connectionString))
				.serverApi(serverApi)
				.build();

		try (MongoClient mongoClient = MongoClients.create(settings)) {
			try {
				MongoDatabase database = mongoClient.getDatabase("admin");
				database.runCommand(new Document("ping", 1));
				System.out.println("Pinged your deployment. You successfully connected to MongoDB!");
			} catch (MongoException e) {
				e.printStackTrace();
			}
		}
	}
}
