package apiClients.clubs;

import models.clubs.get.ClubsGetResponseSuccessModel;

import static io.restassured.RestAssured.given;
import static specs.clubs.ClubsGetSpec.clubsGetRequestSpec;
import static specs.clubs.ClubsGetSpec.clubsGetResponseSuccessSpec;

public class ClubsGetApiClient {
    public static ClubsGetResponseSuccessModel mainReq() {
        return given(clubsGetRequestSpec)
                .when()
                .get("/clubs/")
                .then()
                .spec(clubsGetResponseSuccessSpec)
                .extract()
                .as(ClubsGetResponseSuccessModel.class);
    }
}
