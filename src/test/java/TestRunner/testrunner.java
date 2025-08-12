package TestRunner;

import Controller.Usercontroller;
import Setup.UserModel;
import Setup.setup;
import Utils.utils;
import com.github.javafaker.Faker;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;


import org.apache.commons.configuration.ConfigurationException;

import org.testng.Assert;
import org.testng.annotations.Test;

public class testrunner extends setup {


    @Test(priority = 1 , description = " Login test" )
    public void userLogin() throws ConfigurationException {
      Usercontroller usercontroller=new Usercontroller(prop);
      UserModel userModel=new UserModel();
      userModel.setEmail("admin@roadtocareer.net");
      userModel.setPassword("1234");
      Response res=usercontroller.userLogin(userModel);
      JsonPath jobj=res.jsonPath();
      String token = jobj.get("token");
      System.out.println("Token : " + token);
      utils.saveData("token",token);
    }

    @Test(priority = 2 , description = " create user")
    public void userCreate() throws ConfigurationException {
        Usercontroller usercontroller=new Usercontroller(prop);
        Faker faker = new Faker();
        String name = faker.name().fullName();
        String email = "user" + utils.randomGenerate(1000, 9999) + "@test.com";
        String password = "1234";
        String phoneNumber = "0150" + utils.randomGenerate(1000000, 9999999);
        String nid = String.valueOf(utils.randomGenerate(111111111, 999999999));//value-> String
        String role = "Customer";

        UserModel userModel=new UserModel();
        userModel.setName(name);
        userModel.setEmail(email);
        userModel.setPassword(password);
        userModel.setPhone_number(phoneNumber);
        userModel.setNid(nid);
        userModel.setRole(role);
        Response res =usercontroller.userCreate(userModel);
        System.out.println(res.asString());
        JsonPath jsonObj = res.jsonPath();
        String id = jsonObj.getString("user.id");
        System.out.println("userId :" + id);
        utils.saveData("userId", id);
    }

    @Test(priority = 3 , description = " Search user" )
    public void userSearch() throws ConfigurationException {
        Usercontroller usercontroller=new Usercontroller(prop);
        Response res=usercontroller.searchUser(Integer.parseInt(prop.getProperty("userId")));
        System.out.println(res.asString());
        JsonPath jobj=res.jsonPath();
        String actualMsg=jobj.getString("message");
        Assert.assertEquals(actualMsg,"User found");
    }

    @Test(priority = 4 , description = " Delete the user" )
    public void userDeleted() throws ConfigurationException {
        Usercontroller usercontroller=new Usercontroller(prop);
        Response res=usercontroller.UserDeleted(Integer.parseInt(prop.getProperty("userId")));
        System.out.println(res.asString());
        JsonPath jobj=res.jsonPath();
        String actualMsg=jobj.getString("message");
        Assert.assertEquals(actualMsg,"User deleted successfully");
    }


}