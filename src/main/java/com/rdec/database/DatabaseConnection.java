package com.rdec.database;
import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
//import com.mongodb.MongoException;
import com.mongodb.ServerApi;
import com.mongodb.ServerApiVersion;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import shadow.org.bson.Document;

public class DatabaseConnection {
	
	//5-11-2025
	static String connectionString = "mongodb+srv://nicky:nicky@cluster0.wpspsaw.mongodb.net/?appName=Cluster0";

	static ServerApi serverApi = ServerApi.builder()
               .version(ServerApiVersion.V1)
               .build();

	
	static MongoClientSettings settings = MongoClientSettings.builder()
               .applyConnectionString(new ConnectionString(connectionString))
               .serverApi(serverApi)
               .build();
	
	
	static MongoClient mongoClient = MongoClients.create(settings);
	static MongoDatabase database = mongoClient.getDatabase("mydatabase"); //sir has "secd" database
    static MongoCollection<Document> c = database.getCollection("users");
    
    
	public static boolean insertUserData(String firstName,String lastName, int phone, String userEmail,String userPassword) {
        
		try {
		c.insertOne(new Document("firstName",firstName)
				.append("lastName", lastName)
				.append("mobileNum",phone)
				.append("userEmail", userEmail)
				.append("userPassword", userPassword)
				.append("isVerified",false)
				);
			return true;
		}catch(Exception e) {
			return false;
		}
	}
	 
	public static boolean verifyUser(String Email) {
		try {
			System.out.println("verfied user function");
			Document user = c.find(new Document("userEmail", Email)).first(); //find user from db by email
			if(user != null) {
	//			boolean status = Boolean.parseBoolean(user.getString("isVerified"));
//				System.out.println(String.valueOf(user.getBoolean("isVerified")));
				Document updatedUser = new Document("$set",new Document("isVerified",true)); //update value 
				c.findOneAndUpdate(user,updatedUser); //send value to db
				return true;
			}else {
				return false;
			}
			
		}catch(Exception e){
			return false;
		}
			 

		 
	}
	
	public static Document loginUser(String Email) {
		Document user = c.find(new Document("userEmail", Email)).first();
		if(user!=null) {
			
			return user;
		}
		return null;
	} 
	
    public static void main(String[] args) {
//        String connectionString = "mongodb+srv://nicky:nicky@cluster0.wpspsaw.mongodb.net/?appName=Cluster0";
//
//        ServerApi serverApi = ServerApi.builder()
//                .version(ServerApiVersion.V1)
//                .build();
//
//        MongoClientSettings settings = MongoClientSettings.builder()
//                .applyConnectionString(new ConnectionString(connectionString))
//                .serverApi(serverApi)
//                .build();

        // Create a new client and connect to the server
//        try (MongoClient mongoClient = MongoClients.create(settings)) {
//            try {
//                // Send a ping to confirm a successful connection
////                MongoDatabase database = mongoClient.getDatabase("mydatabase"); //sir has "secd" database
////                MongoCollection<Document> c = database.getCollection("users");
////                c.insertOne(new Document("firstName","Nicky").append("lastName","Singhal").append("email","nickysinghal111@gmail.com"));
////                //for saving password use bcrypt
//                
//                
////                database.runCommand(new Document("ping", 1));
//                System.out.println("Pinged your deployment. You successfully connected to MongoDB!");
//            } catch (MongoException e) {
//                e.printStackTrace();
//            }
//        }
    }
}
