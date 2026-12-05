package TodoApp.src.view;

import java.util.Scanner;

import TodoApp.src.model.User;
import TodoApp.src.model.AccountUser;

public class LoginMenuView {
    private Scanner scanner = new Scanner(System.in);

    public String displayMenu() {
        System.out.println("ログインメニュー");
        System.out.println("1:アカウント作成");
        System.out.println("2:ログイン");
        System.out.println("9:終了");
        return scanner.nextLine();
    }

    public void invalidMenuNumber() {
        System.out.println("メニューを選択してください");
    }

    public void displayLoginAccount(AccountUser accountUser) {
        System.out.println("アカウントログイン");
        // serviceでIDとパスワードを元にアカウント情報を取得し、displayAccount()に渡す
        displayAccount(accountUser.getUser());
    }

    private void displayAccount(User user) {
        // serviceでDBから取得したアカウント情報を表示する
        System.out.println("ログインID: " + user.getLogInId());
        System.out.println("ユーザー名: " + user.getUserName());
    }

    public void displayAccountMenu() {
        System.out.println("アカウント作成");
    }

    // アカウントの作成に必要な情報の入力を促すメッセージを表示するため
    public String displayMakePassword() {
        System.out.print("パスワードを作成してください >");
        return scanner.nextLine();
    }

    public String displayMakeLogInId() {
        System.out.print("ログインIDを作成してください >");
        return scanner.nextLine();
    }

    public String displayMakeUserName() {
        System.out.print("ユーザー名を作成してください >");
        return scanner.nextLine();
    }

    public void displayInvalidMessage() {
        System.out.println("アカウントの登録に失敗しました。");
    }

    // アカウントの作成に必要な情報を入力するためのメソッド
    public String displayInputPassword() {
        System.out.print("パスワードを入力してください >");
        return scanner.nextLine();
    }

    public String displayInputLogInId() {
        System.out.print("ログインIDを入力してください >");
        return scanner.nextLine();
    }

    public void displayInvalidAccountMessage() {
        System.out.println("アカウント情報が存在しません。");
        System.out.println("ログインIDもしくはパスワードが間違っています。");
    }
}
