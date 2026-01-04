package utilities;

import pages.LoginPage;

public class LoginSessionManager {

    private static boolean isLoggedIn = false;

    public static boolean ensureLogin(String usr,String pwd) {
        if (!isLoggedIn) {
            LoginPage loginPage = new LoginPage();
            loginPage.goToLoginPage(ConfigReader.getProperty("Url"));
            loginPage.login(usr, pwd);
            isLoggedIn = true;
        }
        return isLoggedIn;
    }

    public static void resetLoginFlag() {
        isLoggedIn = false;
    }
}