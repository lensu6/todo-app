package TodoApp.src.controller;

import TodoApp.src.model.AccountUser;
import TodoApp.src.service.LoginService;
import TodoApp.src.view.LoginMenuView;

public class LoginAccountController {

    public AccountUser accountLogin() {
        LoginMenuView loginMenuView = new LoginMenuView();
        String logInIdForSignIn = loginMenuView.displayInputLogInId();
        String passwordForSignIn = loginMenuView.displayInputPassword();
        findUser(logInIdForSignIn, passwordForSignIn);
        // 表示されたアカウント情報を元にタスクに関する処理を続ける
        AccountUser accountUser = findUser(logInIdForSignIn, passwordForSignIn);

        loginMenuView.displayLoginAccount(accountUser);
        // タスクに関する処理を選択するメニューを呼び出す
        return accountUser;
    }

    private AccountUser findUser(String logInIdForSignIn, String passwordForSignIn) {
        LoginService loginService = new LoginService();
        return loginService.findAccount(logInIdForSignIn, passwordForSignIn);
    }
}