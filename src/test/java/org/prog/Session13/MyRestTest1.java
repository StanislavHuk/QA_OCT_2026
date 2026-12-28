package org.prog.Session13;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class MyRestTest1 {

    @Test
    public void MyRestTest1() {
        RequestSpecification requestSpecification = RestAssured.given();
        requestSpecification.baseUri("https://randomuser.me/");
        requestSpecification.basePath("/api");
        requestSpecification.queryParam("inc", "gender,name,nat,location,login");
        requestSpecification.queryParam("noinfo");
        requestSpecification.queryParam("results", 5);

        Response response = requestSpecification.get();
        response.prettyPrint();

        List<String> genders = response.body().path("results[*].gender");
        System.out.println(genders);
        Assert.assertTrue(genders.contains("female"));

        List<Object> streetNumbers =  response.body().path("results[*].location.street.number");
        List<String> streetNames = response.body().path("results[*].location.street.name");
        List<String> sha256 = response.body().path("results[*].login.sha256");

        for (int i = 0; i < genders.size(); i++) {
            Assert.assertNotNull(streetNames.get(i), "Street name is null" + i);
            Assert.assertNotNull(streetNumbers.get(i), "Street number is null" + i);
            Assert.assertNotNull(sha256.get(i), "sha256 is null" + i);
            Assert.assertEquals(sha256.get(i).length(), 64, "sha256 length != 64" + i);
        }

        ValidatableResponse validatableResponse = response.then();
        validatableResponse.statusCode(200);
        validatableResponse.body("results[*].gender", Matchers.hasItem("female"));
        validatableResponse.body("results[*].location.street.name", Matchers.everyItem(Matchers.notNullValue()));
        validatableResponse.body("results[*].location.street.number", Matchers.everyItem(Matchers.notNullValue()));
        validatableResponse.body("results[*].login.sha256", Matchers.everyItem(Matchers.hasLength(64)));
    }
}
