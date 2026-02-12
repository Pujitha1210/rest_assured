package restassured_sample;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;

public class RestAssured_api_sample {

    
    static {
        RestAssured.baseURI = "https://reqres.in";
    }

    
    @DataProvider(name = "userIds")
    public Object[][] userIds() {
        return new Object[][] {
            {1},
            {2},
            {3}
        };
    }

   
    @Test(dataProvider = "userIds")
    public void validateUserApiResponse(int userId) {
       
        Response response = RestAssured.given()
                                       .header("x-api-key", "reqres_28106c860dae4ec790a38d8ae3af87f0")
                                        .pathParam("id", userId)
                                       .when()
                                       .get("/api/users/{id}");

        
        Assert.assertEquals(response.getStatusCode(), 200, "Expected status code 200 for user ID: " + userId);

        
        Assert.assertNotNull(response.getBody(), "Response body should not be null for user ID: " + userId);
    }
}
