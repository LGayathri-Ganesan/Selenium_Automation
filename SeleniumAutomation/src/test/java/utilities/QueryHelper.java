package utilities;
import utilities.DBReader;
import static base.BaseTest.sqldata;
public class QueryHelper {
    public static void settingChange(String settingName, String settingValue) {
        String updateQuery = sqldata.getProperty("updateSettings");
        updateQuery = updateQuery.replace("_VALUE_", settingValue).replace("SETTING__NAME", settingName);
        DBReader.UpdateQuery(updateQuery);
        System.out.println("Updated Setting : " +settingName+" to "+settingValue);
    }
}
