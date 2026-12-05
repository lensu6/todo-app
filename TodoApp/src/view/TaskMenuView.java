package TodoApp.src.view;

import java.util.Scanner;

public class TaskMenuView {
    private Scanner scanner = new Scanner(System.in);

    public String displayMenu() {
        System.out.println("タスクメニュー");
        System.out.println("1:タスク追加");
        System.out.println("2:タスク一覧表示");
        System.out.println("3:タスク更新");
        System.out.println("4:タスク削除");
        System.out.println("9:終了");
        return scanner.nextLine();
    }

    public String displayInputTaskTitle() {
        System.out.print("タスク名を入力してください >");
        return scanner.nextLine();
    }

    public String displayInputTaskDescription() {
        System.out.print("タスクの詳細を入力してください >");
        return scanner.nextLine();
    }

    public String displayInputTaskDueDate() {
        System.out.print("タスクの期限を入力してください(yyyy-MM-ddの形式で入力してください) >");
        return scanner.nextLine().trim();
    }

    public String displayInputTaskPriority() {
        System.out.print("タスクの優先度を入力してください()(HIGH, MEDIUM, LOWのいずれかを入力してください) >");
        return scanner.nextLine();
    }

    public String displayInputTaskState() {
        System.out.print("タスクの状態を入力してください(IN_PROGRESS,COMPLETED,EXPIREDのいずれかを入力してください) >");
        return scanner.nextLine();
    }

    public void InvalidMenuNumber() {
        System.out.println("正しい番号を入力してください。");
    }

    public void displayInvalidDateFormatMessage() {
        System.out.println("期限の形式が正しくありません。yyyy-MM-ddの形式で入力してください。");
    }

    public void displayInvalidTaskPriorityMessage() {
        System.out.println("優先度の形式が正しくありません。HIGH,MEDIUM,LOWのいずれかで入力してください。");
    }

    public void displayInvalidTaskStateMessage() {
        System.out.println("タスクの状態の形式が正しくありません。IN_PROGRESS,COMPLETED,EXPIREDのいずれかで入力してください。");
    }
}
