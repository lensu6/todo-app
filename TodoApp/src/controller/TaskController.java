package TodoApp.src.controller;

import TodoApp.src.view.TaskMenuView;
import TodoApp.src.model.AccountUser;

public class TaskController {
    public void taskController(AccountUser accountUser) {
        TaskMenuView taskMenuView = new TaskMenuView();
        while (true) {
            String taskMenuNumber = taskMenuView.displayMenu();
            switch (taskMenuNumber) {
                case "1": // タスク追加
                    AddTaskController addTaskController = new AddTaskController();
                    addTaskController.addTask(accountUser);
                    break;
                case "9": // 終了
                    return;
                default:
                    taskMenuView.InvalidMenuNumber(); // メニュー番号が不正な場合の処理
                    break;
            }
        }
    }
}
