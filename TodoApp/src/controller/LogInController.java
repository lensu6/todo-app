package TodoApp.src.controller;

import TodoApp.src.view.LoginMenuView;
import TodoApp.src.model.AccountUser;

public class LogInController {
    // ログインに関するする処理
    public void login() {
        LoginMenuView loginMenuView = new LoginMenuView();
        while (true) {

            String loginMenuNumber = loginMenuView.displayMenu();
            switch (loginMenuNumber) {
                case "1": // アカウントにログインし、アカウントの情報を表示する
                    AccountsController accountsController = new AccountsController();
                    accountsController.makeAccountProcess();
                    break;
                case "2": // アカウントの作成
                    LoginAccountController loginAccountContorller = new LoginAccountController();
                    AccountUser accountUser = loginAccountContorller.accountLogin();
                    TaskController taskController = new TaskController();
                    taskController.taskController(accountUser);
                    break;
                case "9": // 終了
                    return;
                default:
                    loginMenuView.invalidMenuNumber(); // メニュー番号が不正な場合の処理
                    break;
            }

        }
    }
}