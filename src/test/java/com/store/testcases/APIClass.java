package com.store.testcases;

//import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

//import org.testng.Assert;
import org.testng.annotations.Test;

public class APIClass  
{
//	@Test
//	public void getUser() throws Exception {
//
//	    HttpClient client = HttpClient.newHttpClient();
//
//	    HttpRequest request = HttpRequest.newBuilder()
//	            .uri(URI.create(
//	                "https://jsonplaceholder.typicode.com/users/2"))
//	            .GET()
//	            .build();
//
//	    HttpResponse<String> response = client.send(
//	            request, HttpResponse.BodyHandlers.ofString());
//
//	    System.out.println(response.statusCode());
//	    System.out.println(response.body());
//
//	    Assert.assertEquals(response.statusCode(), 200);
//	    Assert.assertTrue(response.body().contains("Leanne Graham"));
//}


	

//	@Test
//	public void createPost() throws Exception 
//	{
//	
//		 HttpClient client = HttpClient.newHttpClient();
//
//	        // Request Body
//	        String requestBody = """
//	                {
//	                    "userId": 10,
//	                    "title": "Post Method Created",
//	                    "body": "This is Post method for user id 10....."
//	                }
//	                """;
//
//	        // Create POST Request
//	        HttpRequest request = HttpRequest.newBuilder()
//	                .uri(URI.create(
//	                    "https://jsonplaceholder.typicode.com/posts"))
//	                .header("Content-Type", "application/json")
//	                .POST(HttpRequest.BodyPublishers.ofString(requestBody)) 
//	                .build(); 
//
//	        // Send Request
//	        HttpResponse<String> response = client.send(
//	                request,
//	                HttpResponse.BodyHandlers.ofString());
//
//	        // Print Response
//	        System.out.println("Status Code: " + response.statusCode());
//	        System.out.println("Response Body: " + response.body());
//
//	        // Assertions
//	        Assert.assertEquals(response.statusCode(), 201);
//
//	        Assert.assertTrue(
//	                response.body().contains("Post Method"));
//
//	        Assert.assertTrue(
//	                response.body().contains("This is Post method"));
//		}
	
	@Test
	public void putMethod() throws Exception
	{
		HttpClient client=HttpClient.newHttpClient(); 
		
		String repository="""
				{
					"userId": 1,
				  	"title": "optio molestias id quia eum",
				  	"body": "quo et expedita modi cum officia vel magni\ndoloribus qui repudiandae\nvero nisi sit\nquos veniam quod sed accusamus veritatis error"
				}
				""";
		
		//create put method:
		HttpRequest request=HttpRequest.newBuilder().uri(URI.create("https://jsonplaceholder.typicode.com/posts/10")) 
				.header("Content-Type", "application/json")
				.PUT(HttpRequest.BodyPublishers.ofString(repository)).build();
		
		//send Request:
		HttpResponse<String> response=client.send(request, HttpResponse.BodyHandlers.ofString());
		
		//print response:
		System.out.println("Status code of the put request"+response.statusCode()); 
		System.out.println("Response Body"+response.body());  
	}
		
}
