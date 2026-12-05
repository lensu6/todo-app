package TodoApp.src.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import TodoApp.src.exception.DataAccessException;
import TodoApp.src.model.User;
import TodoApp.src.model.AccountUser;

import java.sql.ResultSet;

//ログインに関する処理を行うクラス
public class LoginService {
        private String REGISTER_ACCOUNT = "INSERT INTO users "
                        + "(password, log_in_id, user_name, created_at) "
                        + "VALUES (?, ?, ?, NOW())";
        private String FIND_ACCOUNT = "SELECT log_in_id, user_name, password, id "
                        + "FROM users "
                        + "WHERE log_in_id = ? AND password = ?";

        // DBに接続してアカウント情報を取得する処理を行う
        public AccountUser findAccount(String logInIdForSignIn, String passwordForSignIn) {
                int id = 0;
                try {
                        try (Connection connection = DbConnection.open();
                                        PreparedStatement preparedStatement = connection
                                                        .prepareStatement(FIND_ACCOUNT);) {
                                preparedStatement.setString(1, logInIdForSignIn);
                                preparedStatement.setString(2, passwordForSignIn);
                                try (ResultSet resultSet = preparedStatement.executeQuery()) {
                                        if (!resultSet.next()) {
                                                return null; // アカウント情報が存在しない場合はnullを返す
                                        }
                                        id = resultSet.getInt("id");
                                        User user = new User(resultSet.getString("log_in_id"),
                                                        resultSet.getString("user_name"),
                                                        resultSet.getString("password"));
                                        return new AccountUser(id, user);
                                }
                        }
                } catch (ClassNotFoundException e) {
                        throw new DataAccessException("データベース接続に失敗しました。", e);
                } catch (SQLException e) {
                        throw new DataAccessException("アカウント情報の取得に失敗しました。", e);
                }
        }

        // DBに接続してアカウント情報を登録する処理を行う
        public void createAccount(User user) throws DataAccessException {
                try {
                        try (Connection connection = DbConnection.open();
                                        PreparedStatement preparedStatement = connection
                                                        .prepareStatement(REGISTER_ACCOUNT);) {
                                preparedStatement.setString(1, user.getPassword());
                                preparedStatement.setString(2, user.getLogInId());
                                preparedStatement.setString(3, user.getUserName());
                                int resultCount = preparedStatement.executeUpdate();
                                if (resultCount == 0) {
                                        throw new DataAccessException("アカウントの登録に失敗しました。", null);
                                }
                        }
                } catch (ClassNotFoundException e) {
                        throw new DataAccessException("データベース接続に失敗しました。", e);
                } catch (SQLException e) {
                        throw new DataAccessException("アカウントの登録に失敗しました。", e);
                }
        }

}
