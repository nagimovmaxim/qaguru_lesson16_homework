package apiClients.users;

import models.users.me.patch.UsersMePatchRequestModel;
import models.users.me.patch.UsersMePatchResponseEmailErrorModel;
import models.users.me.patch.UsersMePatchResponseSuccessModel;
import models.users.me.patch.UsersMePatchResponseTokenErrorModel;

import static io.restassured.RestAssured.given;
import static specs.users.UsersMePatchSpec.*;

public class UsersMePatchApiClient {
    public static UsersMePatchResponseSuccessModel mainReq(UsersMePatchRequestModel body, String accessToken) {
        return given(usersMePatchRequestSpec)
                .body(body)
                .auth().oauth2(accessToken)
                .when()
                .patch("/users/me/")
                .then()
                .spec(usersMePatchResponseSuccessSpec)
                .extract()
                .as(UsersMePatchResponseSuccessModel.class);
    }

    public static UsersMePatchResponseEmailErrorModel wrongEmail(UsersMePatchRequestModel body, String accessToken) {
        return given(usersMePatchRequestSpec)
                .body(body)
                .auth().oauth2(accessToken)
                .when()
                .patch("/users/me/")
                .then()
                .spec(usersMePatchResponseEmailErrorSpec)
                .extract()
                .as(UsersMePatchResponseEmailErrorModel.class);
    }

    public static UsersMePatchResponseTokenErrorModel wrongToken(UsersMePatchRequestModel body, String accessToken) {
        return given(usersMePatchRequestSpec)
                .body(body)
                .auth().oauth2(accessToken)
                .when()
                .patch("/users/me/")
                .then()
                .spec(usersMePatchResponseTokenErrorSpec)
                .extract()
                .as(UsersMePatchResponseTokenErrorModel.class);
    }
}
