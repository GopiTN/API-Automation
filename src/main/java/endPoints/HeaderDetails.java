package endPoints;
import static io.restassured.RestAssured.given;
//import api.payload.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import payloads.userPojo;

public class HeaderDetails {



        public static Response createUser(userPojo payload){
            Response response = given()
                    .contentType(ContentType.JSON)
                    .accept(ContentType.JSON)
                    .body(payload)

                    .when()
                    .post(Routes.post_URL);
            return response;
        }
        public static Response readUser(String userName){
            Response response = given()
                    .pathParam("username",userName)

                    .when()
                    .get(Routes.get_URL);
            return response;
        }
       /* public static Response updateUser(String userName, User payload){
            Response response = given()
                    .contentType(ContentType.JSON)
                    .accept(ContentType.JSON)
                    .pathParam("username", userName)
                    .body(payload)

                    .when()
                    .put(Routes.update_URL);
            return response;
        }*/
        public static Response deleteUser(String userName){
            Response response=given()
                    .pathParam("username",userName)
                    .when()
                    .delete(Routes.delete_URL);
            return response;
        }
    }

   /* public static HashMap<String,String> header (){

        HashMap<String,String> headermap=new HashMap<>();
        headermap.put("Content-type","application");
        headermap.put()
    }*/

