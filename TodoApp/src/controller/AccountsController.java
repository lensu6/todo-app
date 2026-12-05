package TodoApp.src.controller;

import TodoApp.src.exception.DataAccessException;
import TodoApp.src.model.User;
import TodoApp.src.service.LoginService;
import TodoApp.src.view.LoginMenuView;

//DBに接続してアカウント作成する処理を行うクラス
public class AccountsController {
    public void makeAccountProcess() {
        LoginMenuView loginMenuView = new LoginMenuView();
        LoginService loginService = new LoginService();
        loginMenuView.displayAccountMenu();
        User user = makeAccount();
        try {
            loginService.createAccount(user);
        } catch (DataAccessException e) {
            loginMenuView.displayInvalidMessage();
        }
    }

    // アカウント作成に必要な情報を入力するためのメソッド
    private User makeAccount() {
        LoginMenuView loginMenuView = new LoginMenuView();
        String logInId = loginMenuView.displayMakeLogInId();
        String password = loginMenuView.displayMakePassword();
        String userName = loginMenuView.displayMakeUserName();
        User user = new User(logInId, userName, password);
        return user;
    }
}