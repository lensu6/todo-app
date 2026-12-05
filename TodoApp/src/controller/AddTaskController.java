package TodoApp.src.controller;

import TodoApp.src.view.TaskMenuView;
import TodoApp.src.service.TaskService;
import TodoApp.src.model.AccountUser;
import java.time.LocalDate;
import TodoApp.src.exception.DataAccessException;

// タスク追加に関する処理を行うクラス
public class AddTaskController {
    public void addTask(AccountUser accountUser) {
        TaskMenuView taskMenuView = new TaskMenuView();
        TaskService taskService = new TaskService();

        String taskName = taskMenuView.displayInputTaskTitle();
        String taskDescription = taskMenuView.displayInputTaskDescription();
        LocalDate taskDeadline = translateDeadline();
        String taskPriority = inputTaskPriority();
        String taskState = inputTaskState();
        taskService.addTask(accountUser, taskName, taskDescription, taskDeadline, taskPriority, taskState);
    }

    private LocalDate translateDeadline() {
        TaskMenuView taskMenuView = new TaskMenuView();
        TaskService taskService = new TaskService();
        while (true) {
            String taskDeadline = taskMenuView.displayInputTaskDueDate();
            try {
                return taskService.translateDeadline(taskDeadline);
            } catch (DataAccessException e) {
                taskMenuView.displayInvalidDateFormatMessage();
            }
        }
    }

    private String inputTaskPriority() {
        TaskMenuView taskMenuView = new TaskMenuView();
        TaskService taskService = new TaskService();
        while (true) {
            String taskPriority = taskMenuView.displayInputTaskPriority();
            try {
                return taskService.validateTaskPriority(taskPriority);
            } catch (DataAccessException e) {
                taskMenuView.displayInvalidTaskPriorityMessage();
            }
        }
    }

    private String inputTaskState() {
        TaskMenuView taskMenuView = new TaskMenuView();
        TaskService taskService = new TaskService();
        while (true) {
            String taskState = taskMenuView.displayInputTaskState();
            try {
                return taskService.validateTaskState(taskState);
            } catch (DataAccessException e) {
                taskMenuView.displayInvalidTaskStateMessage();
            }
        }
    }
}