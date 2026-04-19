package jdbcconnectivity;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;

import constants.JDBCConstants;
import utilities.FetchDataByJDBCUtility;

public class ReadParticipantDetailsUsingJDBC {

    public static Connection connection;

    public static List<String> getParticipantInfo() throws Exception {
        connection = JdbcConnectionInstance.getDBConnection();
        PreparedStatement preparedStatement = connection.prepareStatement(JDBCConstants.SQL_QUERY);
        ResultSet resultSet = preparedStatement.executeQuery();
        List<String> participantInfoJDBC = FetchDataByJDBCUtility.getParticipantDetails(resultSet);
        return participantInfoJDBC;
    }
}
