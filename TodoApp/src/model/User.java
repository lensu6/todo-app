package TodoApp.src.model;

// userアカウントに関する情報を保存するクラス
public class User {
    private int id;
    private String logInId;
    private String userName;
    private String password;

    public User(String logInId, String userName, String password) {
        this.logInId = logInId;
        this.userName = userName;
        this.password = password;
    }

    public String getPassword() {
        return password;
    }

    public String getLogInId() {
        return logInId;
    }

    public String getUserName() {
        return userName;
    }
}
