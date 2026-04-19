package utilities;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

public class FetchDataByJDBCUtility {

    public static List<String> getParticipantDetails(ResultSet resultSet) throws SQLException {

        List<String> participantInfoJDBC = new LinkedList<>();
        while (resultSet.next()) {
            participantInfoJDBC.add(resultSet.getString(2));
            participantInfoJDBC.add(resultSet.getString(3));
            participantInfoJDBC.add(resultSet.getString(4));
            participantInfoJDBC.add(resultSet.getString(7));
            if (resultSet.getString(6).equalsIgnoreCase("0")) {
                participantInfoJDBC.add("NO");
            } else if (resultSet.getString(6).equalsIgnoreCase("1")) {
                participantInfoJDBC.add("YES");                        // resultSet.getString(6) --> isFaculty
            }
            participantInfoJDBC.add("Test Univeristy1");
        }
        return participantInfoJDBC;
    }
}
