package utilities;

import java.util.LinkedList;
import java.util.List;

import pojos.ParticipantPojo;

public class ReadDataByAPIUtility {

    public static List<String> getParticipantDetails(ParticipantPojo pojoParticipantData) {
        List<String> participantDataList = new LinkedList<>();

        participantDataList.add(pojoParticipantData.getParticipantName());
        participantDataList.add(pojoParticipantData.getParticipantEmail());
        participantDataList.add(pojoParticipantData.getMobile());
        participantDataList.add(pojoParticipantData.getStatus());
        if (pojoParticipantData.getIsFaculty().equalsIgnoreCase("true")) {
            participantDataList.add("YES");
        } else if (pojoParticipantData.getIsFaculty().equalsIgnoreCase("false")) {
            participantDataList.add("NO");
        }
        participantDataList.add(pojoParticipantData.getCollegeName());
        return participantDataList;


    }
}
