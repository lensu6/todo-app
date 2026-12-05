package TodoApp.src.model;

// DBから取得したユーザー情報を保持するクラス
public class AccountUser {
    private int id;
    private User user;

    public AccountUser(int id, User user) {
        this.id = id;
        this.user = user;
    }

    public int getId() {
        return id;
    }

    public User getUser() {
        return user;
    }
}
