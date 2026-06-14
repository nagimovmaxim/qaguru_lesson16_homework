package apiClients.auth;

import models.auth.logout.post.AuthLogoutPostRequestModel;
import models.auth.logout.post.AuthLogoutPostResponseErrorModel;

import static io.restassured.RestAssured.given;
import static specs.auth.AuthLogoutPostSpec.*;

public class AuthLogoutPostApiClient {
    public static void mainReq(AuthLogoutPostRequestModel body) {
        given(authLogoutPostRequestSpec)
                .body(body)
                .when()
                .post("/auth/logout/")
                .then()
                .spec(authLogoutPostResponseSuccessSpec);
    }

    public static AuthLogoutPostResponseErrorModel wrongToken(AuthLogoutPostRequestModel body) {
        return given(authLogoutPostRequestSpec)
                .body(body)
                .when()
                .post("/auth/logout/")
                .then()
                .spec(authLogoutPostResponseErrorSpec)
                .extract()
                .as(AuthLogoutPostResponseErrorModel.class);
    }
}
