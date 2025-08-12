package Controller;

import Setup.UserModel;
import io.restassured.RestAssured;

import io.restassured.response.Response;


import java.util.Properties;

import static io.restassured.RestAssured.given;


public class Usercontroller {


    Properties prop;
    public Usercontroller(Properties prop) {
        this.prop=prop;
    }



    public Response userLogin(UserModel userModel) {
        RestAssured.baseURI=prop.getProperty("baseUrl");
        return given().contentType("application/json").body(userModel).when().post("/user/login");
    }

    public Response userCreate(UserModel userModel) {
        RestAssured.baseURI=prop.getProperty("baseUrl");
        return given().contentType("application/json").body(userModel)
                .header("Authorization","bearer " + prop.getProperty("token"))
                .header("X-AUTH-SECRET-KEY", prop.getProperty("secretKey"))
                .when().post("/user/create");


    }

    public Response searchUser(int userId)
    {    return given().contentType("application/json")
            .header("Authorization","bearer "+ prop.getProperty("token"))
            .when().get("user/search/id/"+userId);
    }

    public Response UserDeleted(int userId)
    {    return given().contentType("application/json")
            .header("Authorization","bearer "+ prop.getProperty("token"))
            .header("X-AUTH-SECRET-KEY", prop.getProperty("secretKey"))
            .when().delete("/user/delete/"+userId);
    }
}
