package apirequest;

import java.util.List;

import io.restassured.RestAssured;
import pojos.ParticipantPojo;
import utilities.ReadDataByAPIUtility;

import static constants.APIRequestConstants.BASE_URI;
import static constants.APIRequestConstants.ENDPOINT_URI;

public class ReadParticipantDetailsUsingAPI {

    public static List<String> getParticipantDetailsUsingAPI() {

        RestAssured.baseURI = BASE_URI;

        ParticipantPojo participantData = RestAssured.given()
                .when()
                .get(ENDPOINT_URI)
                .as(ParticipantPojo.class);
        return ReadDataByAPIUtility.getParticipantDetails(participantData);
    }

}
