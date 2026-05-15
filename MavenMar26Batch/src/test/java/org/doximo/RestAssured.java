package org.doximo;

import org.testng.annotations.Test;
//import rest assured(static)
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;

public class RestAssured {
	
	@Test(priority=1)
	public void getUser() {
		
		when()
		   .get("https://jsonplaceholder.typicode.com/posts/1")
		
		.then()
		  .statusCode(200)
		  .body("userId",equalTo(1))
		  .log().all();
		
	}
	 
	@Test(priority=2)
	public void createUser() {
		
		HashMap d=new HashMap();
		d.put("name","Aksh");
		d.put("job","Tester");
		
		given()
		  .contentType("application/json")
		  .body(d)
		
		.when()
		  .post("https://jsonplaceholder.typicode.com/posts")
		
		.then()
		  .statusCode(201)
		  .log().all();
	}
	
	@Test(priority=3)
	public void updateUser() {
		HashMap d=new HashMap();
		
		d.put("name","Subi");
		d.put("job","Dev");
		
		given()
		  .contentType("application/json")
		  .body(d)
		
		.when()
		  .put("https://jsonplaceholder.typicode.com/posts/1")
		
		.then()
		  .statusCode(200)
		  .log().all();

	}
	
	@Test(priority=4)
	public void deleteUser() {
		given()
		
		.when()
		  .delete("https://jsonplaceholder.typicode.com/posts/1")
		
		.then()
		  .statusCode(200)
		  .log().all();
		
	}
	
	
	
	
	
	
	

}
