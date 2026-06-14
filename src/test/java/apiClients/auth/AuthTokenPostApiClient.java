package apiClients.auth;

import models.auth.token.post.AuthTokenPostRequestModel;
import models.auth.token.post.AuthTokenPostResponseSuccessModel;
import models.auth.token.post.AuthTokenPostResponseWrongCredModel;

import static io.restassured.RestAssured.given;
import static specs.auth.AuthTokenPostSpec.*;

public class AuthTokenPostApiClient {
    public static AuthTokenPostResponseSuccessModel mainReq(AuthTokenPostRequestModel body) {
        return given(authTokenPostRequestSpec)
                .body(body)
                .when()
                .post("/auth/token/")
                .then()
                .spec(authTokenPostResponseSuccessSpec)
                .extract()
                .as(AuthTokenPostResponseSuccessModel.class);
    }

    public static String receiveRefreshToken(AuthTokenPostRequestModel body) {
        return given(authTokenPostRequestSpec)
                .body(body)
                .when()
                .post("/auth/token/")
                .then()
                .spec(authTokenPostResponseSuccessSpec)
                .extract()
                .path("refresh");
    }

    public static String receiveAccessToken(AuthTokenPostRequestModel body) {
        return given(authTokenPostRequestSpec)
                .body(body)
                .when()
                .post("/auth/token/")
                .then()
                .spec(authTokenPostResponseSuccessSpec)
                .extract()
                .path("access");
    }

    public static AuthTokenPostResponseWrongCredModel wrongCreds(AuthTokenPostRequestModel body) {
        return given(authTokenPostRequestSpec)
                .body(body)
                .when()
                .post("/auth/token/")
                .then()
                .spec(authTokenPostResponseWrongCredSpec)
                .extract()
                .as(AuthTokenPostResponseWrongCredModel.class);
    }
}
