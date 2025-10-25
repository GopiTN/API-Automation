package testcases;

import com.github.javafaker.Faker;
import endPoints.HeaderDetails;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.junit.Assert;
import org.testng.annotations.Test;
import payloads.userPojo;

public class UserCases {

    @Test
    public void postValidation() {
        Faker faker = new Faker();
        userPojo userPojo = new userPojo();
        userPojo.setId(faker.number().hashCode());
        userPojo.setUsername(faker.name().username());
        userPojo.setPassword(String.valueOf(faker.number().hashCode()));
        userPojo.setPhone(faker.phoneNumber().phoneNumber());
        userPojo.setEmail(faker.name().username().toLowerCase() + "@gmail.com");
        userPojo.setFirstName(faker.name().firstName());
        userPojo.setLastNameName(faker.name().lastName());

        Response postResponse = HeaderDetails.createUser(userPojo);
       System.out.println( postResponse.asPrettyString());
      //  Response getRes = HeaderDetails.readUser(userName);
       // Assert.assertEquals(postResponse.getStatusCode(), 200);
    }

    public void getValidate(){

        Response getRes = HeaderDetails.readUser("961160488");
        System.out.println("getvalidate");
        System.out.println( getRes.asPrettyString());
    }
}
       /* int statusCode = postResponse.getStatusCode();

        // Validate HTTP status code
        if (statusCode == 200) {
            System.out.println("Test Passed: Status code is 200");
        } else {
            System.out.println("Test Failed: Expected status code 200 but got " + statusCode);
        }*/

    /*    // Parse response body
        JsonPath jsonPath = new JsonPath(postResponse.getBody().asString());
        int responseCode = jsonPath.getInt("code");

        // Validate 'code' field in response body
        if (responseCode == 200) {
            System.out.println("Test Passed: Response code in body is 200");
        } else {
            System.out.println("Test Failed: Expected response code 200 but got " + responseCode);
        }

        // Print full response (optional - for debugging)
        System.out.println("Response Body: " + postResponse.getBody().asString());
    }
    }

  /*  public void getValidation(){

    }
    public void putValidation(){

    }
    public void deleteValidation(){

    }*/

